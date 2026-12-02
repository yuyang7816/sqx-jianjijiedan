package com.sqx.modules.tbCoupon.controller.coupon.app;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.sys.controller.AbstractController;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.entity.TbCouponList;
import com.sqx.modules.tbCoupon.service.TbCouponListService;
import com.sqx.modules.tbCoupon.service.TbCouponService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@Api(value = "用户端-优惠券包", tags = {"用户端-优惠券包"})
@RequestMapping(value = "/app/couponList")
public class AppCouponListController extends AbstractController {

    @Autowired
    private TbCouponListService couponListService;
    @Autowired
    private TbCouponService couponService;


    @GetMapping("/selectCouponList")
    @ApiOperation("查询优惠券卡包列表")
    public Result selectCouponList(){
        List<TbCouponList> tbCouponListList = couponListService.list(new QueryWrapper<TbCouponList>()
                .eq("status", 1));
        return Result.success().put("data",tbCouponListList);
    }

    @GetMapping("/selectCouponDetails")
    @ApiOperation("查询卡包详细信息")
    public Result selectCouponDetails(Long couponListId){
        TbCouponList couponList = couponListService.getById(couponListId);
        List<TbCoupon> tbCouponList=new ArrayList<>();
        for(String couponId:couponList.getCouponIds().split(",")){
            TbCoupon coupon = couponService.getById(Long.parseLong(couponId));
            tbCouponList.add(coupon);
        }
        couponList.setCouponList(tbCouponList);
        return Result.success().put("data",couponList);
    }




}