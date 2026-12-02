package com.sqx.modules.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.api.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserBrowseDao;
import com.sqx.modules.app.dao.UserFollowDao;
import com.sqx.modules.app.dao.UserVisitorDao;
import com.sqx.modules.app.entity.UserBrowse;
import com.sqx.modules.app.entity.UserFollow;
import com.sqx.modules.app.entity.UserVisitor;
import com.sqx.modules.app.response.UserFollowResponse;
import com.sqx.modules.app.service.UserBrowseService;
import com.sqx.modules.fixedClassify.entity.FixedClassify;
import com.sqx.modules.fixedClassify.service.FixedClassifyService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Service
public class UserBrowseServiceImpl extends ServiceImpl<UserBrowseDao, UserBrowse> implements UserBrowseService {
    @Autowired
    private UserFollowDao userFollowDao;
    @Autowired
    private UserVisitorDao userVisitorDao;
    @Autowired
    private UserBrowseDao userBrowseDao;
    @Autowired
    private FixedClassifyService fixedClassifyService;
    private ReentrantReadWriteLock reentrantReadWriteLock=new ReentrantReadWriteLock(true);

    @Override
    public Result selectMyVisitor(Long userId, Long page, Long limit) {
        //查询我的访客
        IPage<UserFollowResponse> iPage = new Page(page, limit);
        return Result.success().put("data", new PageUtils(userVisitorDao.selectMyVisitor(iPage, userId)));
    }

    @Override
    public Result selectMyBrowse(Long userId, Long page, Long limit) {
        //查询我的浏览
        IPage<UserFollowResponse> iPage = new Page(page, limit);
        IPage iPage1 = baseMapper.selectMyBrowse(iPage, userId);
        return Result.success().put("data", new PageUtils(iPage1));
    }

    @Override
    public Result selectAmount(Long userId) {
        Map<String, Object> map = new HashMap<>();
        baseMapper.selectMyVisitor1(userId);
        map.put("fans", userFollowDao.selectFans1(userId).size());
        map.put("follow", userFollowDao.selectMyFollow1(userId).size());
        map.put("visitor", userVisitorDao.selectMyVisitor1(userId).size());
        map.put("browse", userBrowseDao.selectCount(new QueryWrapper<UserBrowse>().eq("user_id", userId)));
        return Result.success().put("data", map);
    }

    @Override
    public Result addAmount(Long userId,Long takingId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            UserBrowse userBrowse = baseMapper.selectOne(new QueryWrapper<UserBrowse>().eq("user_id", userId).eq("taking_id", takingId));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            if (userBrowse != null) {
                userBrowse.setUpdateTime(simpleDateFormat.format(new Date()));
                baseMapper.updateById(userBrowse);
            } else {
                UserBrowse userBrowse1 = new UserBrowse();
                userBrowse1.setUserId(userId);
                userBrowse1.setTakingId(takingId);
                userBrowse1.setUpdateTime(simpleDateFormat.format(new Date()));
                baseMapper.insert(userBrowse1);
            }
            return Result.success();
        }catch (Exception e){
            e.printStackTrace();
            log.error("添加浏览记录异常："+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @Override
    public Result addVisitor(Long userId, Long byBrowseId) {
        reentrantReadWriteLock.writeLock().lock();
        try{
            if (userId.equals(byBrowseId)) {
                return Result.success();
            } else if (byBrowseId == null) {
                return Result.success();
            } else {
                UserVisitor userVisitor = userVisitorDao.selectOne(new QueryWrapper<UserVisitor>().eq("user_id", userId).eq("by_user_id", byBrowseId));
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                if (userVisitor != null) {
                    userVisitor.setUpdateTime(simpleDateFormat.format(new Date()));
                    userVisitorDao.updateById(userVisitor);
                } else {
                    UserVisitor userVisitor1 = new UserVisitor();
                    userVisitor1.setUserId(userId);
                    userVisitor1.setByUserId(byBrowseId);
                    userVisitor1.setUpdateTime(simpleDateFormat.format(new Date()));
                    userVisitorDao.insert(userVisitor1);
                }
                return Result.success();
            }
        }catch (Exception e){
            e.printStackTrace();
            log.error("添加访客记录："+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @Override
    public Result deleteMyVisitor(Long id) {
        UserVisitor userVisitor = userVisitorDao.selectById(id);
        if (userVisitor == null) {
            return Result.error("访客已被删除！");
        } else {
            int i = userVisitorDao.deleteById(userVisitor.getId());
            if (i > 0) {
                return Result.success();
            } else {
                return Result.error();
            }
        }

    }

    @Override
    public Result deleteMyBrowse(Long id) {

        UserBrowse userBrowse = userBrowseDao.selectById(id);
        if (userBrowse == null) {
            return Result.error("足迹已被删除！");
        } else {
            int i = userBrowseDao.deleteById(id);
            if (i > 0) {
                return Result.success();
            } else {
                return Result.error();
            }
        }
    }


}
