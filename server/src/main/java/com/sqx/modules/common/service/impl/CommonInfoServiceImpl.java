package com.sqx.modules.common.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.dao.CommonInfoDao;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * @author fang
 * @date 2020/7/8
 */
@Service
public class CommonInfoServiceImpl extends ServiceImpl<CommonInfoDao, CommonInfo> implements CommonInfoService {

    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyService userMoneyService;
    private final CommonInfoDao commonInfoDao;


    @Autowired
    public CommonInfoServiceImpl(CommonInfoDao commonInfoDao) {
        this.commonInfoDao = commonInfoDao;
    }

    @Override
    public Result update(CommonInfo commonInfo) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date now = new Date();
        commonInfo.setCreateAt(sdf.format(now));
        commonInfoDao.updateById(commonInfo);
        //如果是修改保证金
        if (commonInfo.getType() == 616) {
            List<UserEntity> list = userService.selectAuthUserList();
            for (UserEntity userEntity : list) {
                UserEntity entity = new UserEntity();
                UserMoney userMoney = userMoneyService.getOne(new QueryWrapper<UserMoney>().eq("user_id", userEntity.getUserId()));
                if (userMoney.getSafetyMoney().compareTo(new BigDecimal(commonInfo.getValue())) >= 0) {
                    entity.setIsSafetyMoney(1);
                } else {
                    entity.setIsSafetyMoney(0);
                }
                userService.update(entity, new QueryWrapper<UserEntity>().eq("user_id", userEntity.getUserId()));
            }

        }
        return Result.success();
    }


    @Override
    public CommonInfo findOne(int id) {
        return commonInfoDao.findOne(id);
    }

    @Override
    public Result delete(long id) {
        commonInfoDao.deleteById(id);
        return Result.success();
    }


    @Override
    public Result updateBody(CommonInfo commonInfo) {
        commonInfoDao.updateById(commonInfo);
        return Result.success();
    }

    @Override
    public Result findByType(Integer type) {
        return Result.success().put("data", commonInfoDao.findOne(type));
    }

    @Override
    public Result findByTypeAndCondition(String condition) {
        return Result.success().put("data", commonInfoDao.findByCondition(condition));
    }


}