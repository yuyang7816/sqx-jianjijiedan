package com.sqx.modules.tbCoupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.tbCoupon.dao.CouponCardTypeDao;
import com.sqx.modules.tbCoupon.dao.TbCouponDao;
import com.sqx.modules.tbCoupon.entity.CouponCardType;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.service.CouponCardTypeService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CouponCardTypeServiceImpl extends ServiceImpl<CouponCardTypeDao, CouponCardType> implements CouponCardTypeService {

    @Autowired
    private TbCouponDao couponDao;

    @Override
    public Result selectCouponCardTypeList(Integer page, Integer limit, String couponTypeName, Integer status){
        Page<CouponCardType> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<CouponCardType> couponCardTypePage = baseMapper.selectPage(pages, new QueryWrapper<CouponCardType>()
                .eq(StringUtils.isNotBlank(couponTypeName), "coupon_type_name", couponTypeName)
                .eq(status != null && status != 0, "status", status).orderByAsc("create_time"));
        List<CouponCardType> records = couponCardTypePage.getRecords();
        for(CouponCardType couponCardType:records){
            String[] split = couponCardType.getCouponIds().split(",");
            List<TbCoupon> couponList=new ArrayList<>();
            for(String id:split){
                TbCoupon coupon = couponDao.selectById(Long.parseLong(id));
                couponList.add(coupon);
            }
            couponCardType.setCouponList(couponList);
        }
        return Result.success().put("data",new PageUtils(couponCardTypePage));
    }



}
