package com.sqx.modules.tbCoupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.tbCoupon.dao.CouponCardDao;
import com.sqx.modules.tbCoupon.entity.CouponCard;
import com.sqx.modules.tbCoupon.entity.CouponCardType;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import com.sqx.modules.tbCoupon.service.CouponCardService;
import com.sqx.modules.tbCoupon.service.CouponCardTypeService;
import com.sqx.modules.tbCoupon.service.TbCouponService;
import com.sqx.modules.tbCoupon.service.TbCouponUserService;
import com.sqx.modules.utils.excel.ExcelData;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Service
public class CouponCardServiceImpl extends ServiceImpl<CouponCardDao, CouponCard> implements CouponCardService {

    @Autowired
    private UserService userService;
    @Autowired
    private CouponCardTypeService couponCardTypeService;
    @Autowired
    private TbCouponService couponService;
    @Autowired
    private TbCouponUserService couponUserService;
    private ReentrantReadWriteLock reentrantReadWriteLock=new ReentrantReadWriteLock(true);

    @Async
    @Override
    public void insertCouponCard(Integer num, Long couponCardTypeId){
        String createTime = DateUtils.format(new Date());
        for(int i=0;i<num;i++){
            String couponCardNo = randomCardNo();
            CouponCard couponCard=new CouponCard();
            couponCard.setCouponCardNo(couponCardNo);
            couponCard.setCouponCardTypeId(couponCardTypeId);
            couponCard.setStatus(1);
            couponCard.setCreateTime(createTime);
            baseMapper.insert(couponCard);
        }
    }

    @Override
    public CouponCard selectCouponCard(String couponCardNo){
        return baseMapper.selectOne(new QueryWrapper<CouponCard>().eq(StringUtils.isNotBlank(couponCardNo),"coupon_card_no",couponCardNo));
    }

    @Override
    public Result selectCouponCardList(Integer page,Integer limit,Integer status,String couponCardNo,Long couponCardTypeId,Long userId){
        IPage<CouponCard> couponCardPage = baseMapper.selectPage(new Page<>(page, limit), new QueryWrapper<CouponCard>()
                .eq(status!=null && status != 0, "status", status)
                .eq(StringUtils.isNotBlank(couponCardNo), "coupon_card_no", couponCardNo)
                .eq(userId!=null && userId!=0,"user_id",userId)
                .eq(couponCardTypeId!=null && couponCardTypeId != 0, "coupon_card_type_id", couponCardTypeId));
        List<CouponCard> records = couponCardPage.getRecords();
        for(CouponCard couponCard:records){
            if(couponCard.getUserId()!=null){
                couponCard.setUser(userService.selectUserById(couponCard.getUserId()));
            }
        }
        return Result.success().put("data",new PageUtils(couponCardPage));
    }

    @Override
    public ExcelData excelSdkList(Integer status,String couponCardNo,Long couponCardTypeId,Long userId) {
        List<CouponCard> couponCardList = baseMapper.selectList(new QueryWrapper<CouponCard>()
                .eq(status!=null && status != 0, "status", status)
                .eq(StringUtils.isNotBlank(couponCardNo), "coupon_card_no", couponCardNo)
                .eq(userId!=null && userId!=0,"user_id",userId)
                .eq(couponCardTypeId!=null && couponCardTypeId != 0, "coupon_card_type_id", couponCardTypeId));
        ExcelData data = new ExcelData();
        data.setName("卡密列表");
        List<String> titles = new ArrayList();
        titles.add("编号");titles.add("卡密");titles.add("领取用户");titles.add("状态");titles.add("创建时间");
        data.setTitles(titles);
        List<List<Object>> rows = new ArrayList();
        for(CouponCard couponCard:couponCardList){
            if(couponCard.getUserId()!=null){
                couponCard.setUser(userService.selectUserById(couponCard.getUserId()));
            }
            List<Object> row = new ArrayList();
            row.add(couponCard.getCouponCardId());
            row.add(couponCard.getCouponCardNo());
            if(couponCard.getUser()!=null){
                row.add(couponCard.getUser().getUserName());
            }else{
                row.add("");
            }
            if(couponCard.getStatus().equals(1)){
                row.add("待使用");
            }else{
                row.add("已使用");
            }
            row.add(couponCard.getCreateTime());
            rows.add(row);
        }
        data.setRows(rows);
        return data;
    }


    @Override
    public Result activateCouponCard(Long userId,String couponCardNo){
        reentrantReadWriteLock.writeLock().lock();
        try{
            CouponCard couponCard = selectCouponCard(couponCardNo);
            if(couponCard==null){
                return Result.error("卡密错误！");
            }else if(couponCard.getStatus().equals(2)){
                return Result.error("卡密已被使用！");
            }
            CouponCardType couponCardType = couponCardTypeService.getById(couponCard.getCouponCardTypeId());
            if(couponCardType.getStatus().equals(2)){
                return Result.error("卡密尚未开放！");
            }
            couponCard.setUserId(userId);
            couponCard.setStatus(2);
            baseMapper.updateById(couponCard);
            String[] couponIds = couponCardType.getCouponIds().split(",");
            String createTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            SimpleDateFormat simpleDateFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            List<TbCoupon> couponList=new ArrayList<>();
            for(String couponId:couponIds){
                TbCoupon coupon = couponService.getById(Long.parseLong(couponId));
                Integer endDate = coupon.getValidDays();
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DATE, endDate);
                calendar.add(Calendar.DATE, 1);
                Date date = calendar.getTime();

                TbCouponUser couponUser=new TbCouponUser();
                couponUser.setUserId(userId);
                couponUser.setCouponName(coupon.getCouponName());
                couponUser.setCouponPicture(coupon.getCouponPicture());
                couponUser.setCreateTime(new Date());
                couponUser.setExpirationTime(date);
                couponUser.setMinMoney(coupon.getMinMoney());
                couponUser.setMoney(coupon.getMoney());
                couponUser.setStatus(0);
                couponUserService.save(couponUser);
                couponList.add(coupon);
            }
            return Result.success().put("data",couponList);
        }catch (Exception e){
            log.error("激活优惠券异常："+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }




    public String randomCardNo(){
        Random random=new Random();
        while (true){
            StringBuilder str=new StringBuilder();//定义变长字符串
            //随机生成数字，并添加到字符串
            for(int j=0;j<8;j++){
                str.append(random.nextInt(10));
            }
            //将字符串转换为数字并输出
            String couponCardNo=str.toString();
            CouponCard couponCard = selectCouponCard(couponCardNo);
            if(couponCard==null){
                return couponCardNo;
            }
        }
    }


}
