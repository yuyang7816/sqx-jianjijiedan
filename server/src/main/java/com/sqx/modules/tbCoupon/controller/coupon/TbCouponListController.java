package com.sqx.modules.tbCoupon.controller.coupon;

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
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@Api(value = "管理端-优惠券包", tags = {"管理端-优惠券包"})
@RequestMapping(value = "/couponList")
public class TbCouponListController extends AbstractController {

    @Autowired
    private TbCouponListService couponListService;
    @Autowired
    private TbCouponService couponService;

    @PostMapping("/insertCouponList")
    @ApiOperation("添加优惠券卡包")
    public Result insertCouponList(@RequestBody TbCouponList tbCouponList){
        tbCouponList.setCreateTime(DateUtils.format(new Date()));
        couponListService.save(tbCouponList);
        return Result.success();
    }

    @PostMapping("/updateCouponList")
    @ApiOperation("修改优惠券卡包")
    public Result updateCouponList(@RequestBody TbCouponList tbCouponList){
        couponListService.updateById(tbCouponList);
        return Result.success();
    }

    @PostMapping("/deleteCouponList")
    @ApiOperation("删除优惠券卡包")
    public Result deleteCouponList(Long tbCouponListId){
        couponListService.removeById(tbCouponListId);
        return Result.success();
    }

    @GetMapping("/selectCouponList")
    @ApiOperation("查询优惠券卡包列表")
    public Result selectCouponList(Integer page,Integer limit,String tbCouponListName,Integer status){
        IPage<TbCouponList> tbCouponListIPage = couponListService.page(new Page<>(page, limit), new QueryWrapper<TbCouponList>()
                .eq(StringUtils.isNotEmpty(tbCouponListName), "tb_coupon_list_name", tbCouponListName)
                .eq(status != null, "status", status));
        for(TbCouponList couponLists:tbCouponListIPage.getRecords()){
            List<TbCoupon> couponList=new ArrayList<>();
            for (String couponId:couponLists.getCouponIds().split(",")){
                TbCoupon coupon = couponService.getById(Long.parseLong(couponId));
                couponList.add(coupon);
            }
            couponLists.setCouponList(couponList);
        }
        return Result.success().put("data",tbCouponListIPage);
    }





}