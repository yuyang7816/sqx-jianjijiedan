package com.sqx.modules.tbCoupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.entity.UserVip;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.app.service.UserVipService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.tbCoupon.dao.TbCouponUserDao;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.entity.TbCouponList;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import com.sqx.modules.tbCoupon.service.TbCouponListService;
import com.sqx.modules.tbCoupon.service.TbCouponService;
import com.sqx.modules.tbCoupon.service.TbCouponUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestAttribute;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author www.javacoder.top
 * @since 2022-11-18
 */
@Service
public class TbCouponUserServiceImpl extends ServiceImpl<TbCouponUserDao, TbCouponUser> implements TbCouponUserService {
    @Autowired
    private TbCouponService tbCouponService;
    @Autowired
    private TbCouponUserDao couponUserDao;
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private TbCouponListService couponListService;
    @Autowired
    private UserVipService userVipService;
    private ReentrantReadWriteLock reentrantReadWriteLock=new ReentrantReadWriteLock(true);

    @Override
    public IPage<TbCouponUser> getMyCouponList(Integer page, Integer limit, TbCouponUser couponUser) {

        Page<TbCouponUser> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return couponUserDao.getMyCouponList(pages,couponUser);
    }

    @Override
    public Result receiveEnvelope(Long userId) {
        UserEntity userEntity = userService.getById(userId);
        if (userEntity.getIsNewPeople() != 1) {
            return Result.error("你不是新人，暂时无法领取");
        }
        CommonInfo commonInfo = commonInfoService.findOne(308);
        if (commonInfo != null && commonInfo.getValue().equals("0")) {
            return Result.error("新人优惠券暂未开启");
        }
        String value = commonInfoService.findOne(307).getValue();
        for (String couponIdStr:value.split(",")){
            TbCoupon coupon = tbCouponService.getById(Long.parseLong(couponIdStr));
            giveCoupon(coupon, userId);
        }
        userEntity.setIsNewPeople(0);
        userService.updateById(userEntity);
        return Result.success();
    }

    @Override
    public Result receiveActivity(Long userId, Long couponId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            TbCoupon tbCoupon = tbCouponService.getById(couponId);
            if (tbCoupon.getIsEnable() != 1) {
                return Result.error("当期活动已关闭");
            }
            Integer num = couponUserDao.selectCount(new QueryWrapper<TbCouponUser>().eq("user_id", userId).eq("coupon_id", tbCoupon.getCouponId()));
            if (tbCoupon.getMaxReceive() != 0) {
                if (tbCoupon.getMaxReceive() <= num) {
                    return Result.error("当前可领取的数量已到达上限");
                }
            }
            if(tbCoupon.getCouponNum()<=0){
                return Result.error("优惠券领取完了");
            }
            giveCoupon(tbCoupon, userId);
            tbCoupon.setCouponNum(tbCoupon.getCouponNum()-1);
            tbCouponService.updateById(tbCoupon);
            return Result.success();
        }catch (Exception e){
            e.printStackTrace();
            log.error("领取优惠券报错："+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }
    /**
     * 赠送优惠券计算
     *
     * @param tbCoupon
     * @param userId
     */
    @Override
    public void giveCoupon(TbCoupon tbCoupon, Long userId) {
        TbCouponUser couponUser = new TbCouponUser();
        //copy对象
        BeanUtils.copyProperties(tbCoupon, couponUser);
        couponUser.setUserId(userId);
        couponUser.setCreateTime(new Date());
        //是否是永久有效
        if (tbCoupon.getValidDays() != null && tbCoupon.getValidDays() != 0) {
            //如果不是永久
            Calendar instance = Calendar.getInstance();
            instance.setTime(new Date());
            instance.add(Calendar.DATE, tbCoupon.getValidDays());
            couponUser.setExpirationTime(instance.getTime());
            couponUser.setValidDays(tbCoupon.getValidDays());
        } else {
            couponUser.setValidDays(0);
        }
        couponUser.setStatus(0);
        couponUserDao.insert(couponUser);
    }

    @Override
    public Result giveUserCoupon(String userIds, Long couponId) {
        TbCoupon tbCoupon = tbCouponService.getById(couponId);
        String[] split = userIds.split(",");
        for (String userId : split) {
                giveCoupon(tbCoupon, Long.valueOf(userId));
        }
        return Result.success();
    }

    @Override
    public int getMyCouponCount(Long userId) {
        return baseMapper.selectCount(new QueryWrapper<TbCouponUser>().eq("status", 0).eq("user_id", userId));
    }

    @Override
    public Result payCouponList(Long couponListId,Long userId){
        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
        TbCouponList tbCouponList = couponListService.getById(couponListId);
        if(tbCouponList.getPrice().doubleValue()>userMoney.getMoney().doubleValue()){
            return Result.error("账户余额不足");
        }
        userMoneyService.updateMoney(2,userId,tbCouponList.getPrice());
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setMoney(tbCouponList.getPrice());
        userMoneyDetails.setUserId(userId);
        userMoneyDetails.setContent("零钱购买卡包：" + tbCouponList.getTbCouponListName());
        userMoneyDetails.setTitle("购买优惠券卡包");
        userMoneyDetails.setType(2);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        userMoneyDetails.setCreateTime(simpleDateFormat.format(new Date()));
        userMoneyDetailsService.save(userMoneyDetails);
        for (String couponIdStr:tbCouponList.getCouponIds().split(",")){
            TbCoupon coupon = tbCouponService.getById(Long.parseLong(couponIdStr));
            giveCoupon(coupon, userId);
        }
        return Result.success();
    }


    /*@Scheduled(cron = "0 0 0 1 * *")
    public void sendVipCoupon(){
        String value = commonInfoService.findOne(656).getValue();
        if("是".equals(value)){
            String couponIds = commonInfoService.findOne(657).getValue();
            List<UserVip> userVipList = userVipService.list(new QueryWrapper<UserVip>().eq("is_vip", 1));
            for (UserVip userVip:userVipList){
                for (String couponIdStr:couponIds.split(",")){
                    TbCoupon coupon = tbCouponService.getById(Long.parseLong(couponIdStr));
                    giveCoupon(coupon, userVip.getUserId());
                }
            }
        }
    }
*/




}
