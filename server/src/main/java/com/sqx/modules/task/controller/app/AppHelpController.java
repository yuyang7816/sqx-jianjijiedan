package com.sqx.modules.task.controller.app;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.task.entity.HelpOrder;
import com.sqx.modules.task.entity.HelpTake;
import com.sqx.modules.task.service.HelpOrderService;
import com.sqx.modules.task.service.HelpTakeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author fang
 * @date 2021/1/8
 */
@RestController
@Api(value = "用户端-订单", tags = {"用户端-订单"})
@RequestMapping(value = "/app/help")
public class AppHelpController {

    @Autowired
    private HelpOrderService helpOrderService;
    @Autowired
    private HelpTakeService helpTakeService;
    @Autowired
    private CommonInfoService commonInfoService;

    @Login
    @PostMapping("/saveHelpOrder")
    @ApiOperation("发布订单")
    @ResponseBody
    public Result saveHelpOrder(@RequestBody HelpOrder helpOrder, @RequestAttribute Long userId) {
        helpOrder.setUserId(userId);
        return helpOrderService.saveBody(helpOrder);
    }

    @Login
    @PostMapping("/updateHelpOrder")
    @ApiOperation("完善需求")
    @ResponseBody
    public Result updateHelpOrder(@RequestBody HelpOrder helpOrder) {
        return helpOrderService.updateHelpOrderById(helpOrder);
    }

    @Login
    @PostMapping("/payMoney")
    @ApiOperation("零钱去支付")
    public Result payMoney(Long ordersId) {
        return helpOrderService.payMoney(ordersId);
    }

    @Login
    @PostMapping("/deleteHelpOrder")
    @ApiOperation("删除")
    @ResponseBody
    public Result deleteHelpOrder(Long helpOrderId) {
        return helpOrderService.deleteById(helpOrderId);
    }

    @Login
    @PostMapping("/outHelpOrder")
    @ApiOperation("下架任务")
    @ResponseBody
    public Result outHelpOrder(Long helpOrderId) {
        return helpOrderService.outHelpOrder(helpOrderId);
    }

    @Login
    @PostMapping("/saveHelpTake")
    @ApiOperation("接单")
    @ResponseBody
    public Result saveHelpTake(@RequestBody HelpTake helpTake, @RequestAttribute Long userId) {
        helpTake.setUserId(userId);
        return helpTakeService.saveBody(helpTake);
    }

    @Login
    @PostMapping("/uploadVideoUrlOrders")
    @ApiOperation("上传视频")
    public Result uploadVideoUrlOrders(Long helpTakeId, @RequestAttribute("userId") Long userId,String videoUrl,String imageUrl) {
        return helpTakeService.uploadVideoUrlOrders(helpTakeId, userId, videoUrl,imageUrl);
    }

    @Login
    @PostMapping("/accomplishOrders")
    @ApiOperation("完成订单")
    @ResponseBody
        public Result accomplishOrders(Long helpOrderId, @RequestAttribute("userId") Long userId) {
        return helpTakeService.accomplishOrders(helpOrderId,userId,null);
    }

    @Login
    @PostMapping("/anewOrders")
    @ApiOperation("重新拍")
    @ResponseBody
    public Result anewOrders(Long helpOrderId, @RequestAttribute("userId") Long userId,String userAuditContent) {
        return helpTakeService.anewOrders(helpOrderId,userId,userAuditContent);
    }

    @PostMapping("/transferOrder")
    @ApiOperation("转单")
    public Result transferOrder(Long orderId, Long userId) {
        return helpTakeService.adminDistributionOrder(orderId, userId);
    }

    @Login
    @PostMapping("/offerOrder")
    @ApiOperation("报价")
    @ResponseBody
    public Result offerOrder(Long id, BigDecimal offerMoney,Integer userType, @RequestAttribute Long userId) {
        return helpTakeService.offerOrder(id, offerMoney,userType, userId);
    }

    @Login
    @PostMapping("/choiceBidding")
    @ApiOperation("选择报价人并支付金额")
    public Result choiceBidding(Long orderId, Long biddingId,Long couponId) {
        return helpOrderService.choiceBidding(orderId, biddingId,couponId);
    }

    @Login
    @PostMapping("/endHelpTake")
    @ApiOperation("取消接单")
    @ResponseBody
    public Result endHelpTake(Long id) {
        return helpTakeService.endHelpTake(id);
    }


    @Login
    @PostMapping("/endBidding")
    @ApiOperation("取消报价")
    @ResponseBody
    public Result endBidding(Long id) {
        return helpTakeService.endBidding(id);
    }


    @GetMapping("selectNewHelpOrderList")
    @ApiOperation("订单查询")
    @ResponseBody
    public Result selectNewHelpOrderList(Integer page, Integer limit, Long gameId, String latitude, String longitude, Integer sort, Integer taskType,
                                         String classifyId, Long userId,String title,Integer status) {
        return helpOrderService.selectNewHelpOrderList(page, limit, gameId, latitude, longitude, sort, taskType, classifyId, userId,title,status);
    }

    @GetMapping("/selectHelpOrderDetails")
    @ApiOperation("查看详细信息")
    @ResponseBody
    public Result selectHelpOrderDetails(Long helpOrderId, Long userId, Long userIds,String longitude,String latitude) {
        HelpOrder helpOrder = helpOrderService.selectHelpOrderById(helpOrderId, userId, userIds,longitude,latitude);
        return Result.success().put("data", helpOrder);
    }

    @Login
    @GetMapping("/selectRunHelpOrder")
    @ApiOperation("我的订单-订单")
    @ResponseBody
    public Result selectRunHelpOrder(Integer page, Integer limit, Integer status, Integer taskType,
                                     String orderNo, String deliveryTime,
                                     @RequestAttribute Long userId,String content,String gameId) {
        return helpTakeService.selectRunHelpOrder(page, limit, status, taskType, orderNo,deliveryTime, userId,content,gameId);
    }

    @Login
    @GetMapping("/getMyOfferOrder")
    @ApiOperation("我的报价列表")
    public Result getMyOfferOrder(Integer page, Integer limit, Integer status, @RequestAttribute Long userId) {
        return Result.success().put("data", helpTakeService.getMyOfferOrder(page, limit, status, userId));
    }


    @Login
    @GetMapping("/selectCreateHelpOrder")
    @ApiOperation("我的订单-发布订单")
    @ResponseBody
    public Result selectCreateHelpOrder(Integer page, Integer limit, Integer status, @RequestAttribute Long userId, Long gameId) {
        return helpOrderService.selectCreateHelpOrder(page, limit, status, userId, gameId);

    }

    @Login
    @GetMapping("/selectHelpTakeList")
    @ApiOperation("查询已接单的接单订单")
    @ResponseBody
    public Result selectHelpTakeList(Integer page, Integer limit, Integer status, String phone, Integer taskType, Long rideUserId,
                                     String rideName,Long gameId,String orderNo) {
        return helpTakeService.selectRunHelpOrder(page, limit, status, phone, null, null, taskType, rideUserId, rideName,gameId,orderNo);
    }


    @ApiOperation("修改预约时间和备注")
    @PostMapping("/updateTimeAndRemarks")
    public Result updateTimeAndRemarks(Long helpOrderId, String deliveryTime, String remarks) {
        return helpOrderService.updateTimeAndRemarks(helpOrderId, deliveryTime, remarks);
    }

    @ApiOperation("统计订单成交量")
    @GetMapping("/selectHelpOrderCount")
    public Result selectHelpOrderCount() {
        CommonInfo one = commonInfoService.findOne(299);
        int num = Integer.parseInt(one.getValue());
        int count = helpOrderService.count(new QueryWrapper<HelpOrder>().ne("status", 1).ne("status", 5));
        int random = (int) ((5 - 1 + 1) * Math.random() + 1);
        one.setValue(count + num + random + "");
        commonInfoService.update(one);
        return Result.success().put("data", one.getValue());
    }

    @Login
    @ApiOperation("根据员工id统计订单")
    @GetMapping("/getCompanyOrderCount")
    public Result getCompanyOrderCount(@RequestAttribute("userId") Long userId) {
        return Result.success().put("data", helpTakeService.getCompanyOrderCount(userId));
    }

    @Login
    @ApiOperation("查询师傅和用户之前是否有正在进行中的订单")
    @GetMapping("/selectHelpCountByUserIdAndRiderUserId")
    public Result selectHelpCountByUserIdAndRiderUserId(Long userId,Long riderUserId){
        return Result.success().put("data",helpOrderService.selectHelpCountByUserIdAndRiderUserId(userId, riderUserId));
    }




}