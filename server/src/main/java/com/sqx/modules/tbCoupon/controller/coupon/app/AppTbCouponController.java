package com.sqx.modules.tbCoupon.controller.coupon.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.sys.controller.AbstractController;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.service.TbCouponService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@Api(value = "管理端-优惠券", tags = {"管理端-优惠券"})
@RequestMapping(value = "/app/coupon/")
public class AppTbCouponController extends AbstractController {

    @Autowired
    private TbCouponService tbCouponService;
    @Autowired
    private CommonInfoService commonInfoService;

    @ApiOperation("获取优惠券列表")
    @GetMapping(value = "getCouponPageList")
    public Result getCouponPageList(Integer page, Integer limit, TbCoupon tbCoupon) {
        tbCoupon.setIsEnable(1);
        tbCoupon.setDeleteFlag(0);
        return Result.success().put("data", tbCouponService.getCouponPageList(page, limit, tbCoupon));
    }

    @ApiOperation("新人优惠卷列表")
    @GetMapping(value = "selectNewUserCoupon")
    public Result selectNewUserCoupon() {
        String value = commonInfoService.findOne(307).getValue();
        List<TbCoupon> couponList=new ArrayList<>();
        for (String couponId:value.split(",")){
            TbCoupon coupon = tbCouponService.getById(Long.parseLong(couponId));
            couponList.add(coupon);
        }
        return Result.success().put("data", couponList);
    }


}