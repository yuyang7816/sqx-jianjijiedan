package com.sqx.modules.task.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.task.entity.HelpOrder;
import com.sqx.modules.task.entity.HelpTake;
import com.sqx.modules.task.service.HelpOrderService;
import com.sqx.modules.task.service.HelpTakeService;
import com.sqx.modules.utils.excel.ExcelData;
import com.sqx.modules.utils.excel.ExportExcelUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author fang
 * @date 2021/1/8
 */
@RestController
@Api(value = "管理端-订单", tags = {"管理端-订单"})
@RequestMapping(value = "/help")
public class HelpController {


    @Autowired
    private HelpOrderService helpOrderService;
    @Autowired
    private HelpTakeService helpTakeService;


    @PostMapping("/saveHelpOrder")
    @ApiOperation("发布订单")
    @ResponseBody
    public Result saveHelpOrder(@RequestBody HelpOrder helpOrder) {
        return helpOrderService.adminSaveBody(helpOrder);
    }

    @PostMapping("/updateHelpOrder")
    @ApiOperation("完善需求")
    @ResponseBody
    public Result updateHelpOrder(@RequestBody HelpOrder helpOrder) {
        return helpOrderService.updateHelpOrderByIds(helpOrder);
    }

    @PostMapping("/deleteHelpOrder")
    @ApiOperation("删除")
    @ResponseBody
    public Result deleteHelpOrder(Long helpOrderId) {
        return helpOrderService.deleteById(helpOrderId);
    }

    @PostMapping("/outHelpOrder")
    @ApiOperation("下架任务")
    @ResponseBody
    public Result outHelpOrder(Long helpOrderId) {
        return helpOrderService.outHelpOrder(helpOrderId);
    }

    @Login
    @PostMapping("/accomplishOrders")
    @ApiOperation("完成订单")
    @ResponseBody
    public Result accomplishOrders(Long helpOrderId) {
        return helpTakeService.accomplishOrders(helpOrderId,null,1);
    }

    @PostMapping("/saveHelpTake")
    @ApiOperation("接单")
    @ResponseBody
    public Result saveHelpTake(@RequestBody HelpTake helpTake) {
        return helpTakeService.saveBody(helpTake);
    }

    @PostMapping("/endHelpTake")
    @ApiOperation("放弃接单")
    @ResponseBody
    public Result endHelpTake(Long id) {
        return helpTakeService.endHelpTake(id);
    }


    @GetMapping("/selectNewHelpOrderList")
    @ApiOperation("最新")
    @ResponseBody
    public Result selectNewHelpOrderList(Integer page, Integer limit, Long gameId, String latitude, String longitude, Integer sort,
                                         Integer taskType,String classifyId,Long userId,String title,Integer status) {
        return helpOrderService.selectNewHelpOrderList(page, limit, gameId, latitude, longitude, sort,taskType,classifyId, userId,title,status);
    }

    @GetMapping("/selectHelpOrderDetails")
    @ApiOperation("查看详细信息")
    @ResponseBody
    public Result selectHelpOrderDetails(Long helpOrderId, Long userId,Long userIds) {
        HelpOrder helpOrder = helpOrderService.selectHelpOrderById(helpOrderId, userId, userIds,null,null);
        return Result.success().put("data", helpOrder);
    }

    @GetMapping("/selectRunHelpOrder")
    @ApiOperation("我的订单-订单")
    @ResponseBody
    public Result selectRunHelpOrder(Integer page, Integer limit, Integer status, Integer taskType,String orderNo,
                                     String deliveryTime, Long userId,String content,String gameId) {
        return helpTakeService.selectRunHelpOrder(page, limit, status, taskType,orderNo,deliveryTime,userId,content,gameId);
    }

    @GetMapping("/selectCreateHelpOrder")
    @ApiOperation("我的订单-发布订单")
    @ResponseBody
    public Result selectCreateHelpOrder(Integer page, Integer limit, Integer status, Long userId, Long gameId) {
        return helpOrderService.selectCreateHelpOrder(page, limit, status, userId, gameId);

    }

    @GetMapping("/selectStatusHelpOrder")
    @ApiOperation("查询待审核的订单")
    @ResponseBody
    public Result selectStatusHelpOrder(Integer page, Integer limit, String phone, String content, Integer status, Long gameId, Integer taskType,String orderNo) {
        return helpOrderService.selectStatusHelpOrder(page, limit, phone, content, status, gameId, taskType,orderNo);
    }

    @GetMapping("/selectHelpTakeList")
    @ApiOperation("查询已接单的接单订单")
    @ResponseBody
    public Result selectHelpTakeList(Integer page, Integer limit, Integer status, String phone, String startTime, String endTime,
                                     Integer taskType,Long rideUserId,String rideName,Long gameId,String orderNo) {
        return helpTakeService.selectRunHelpOrder(page, limit, status, phone, startTime, endTime, taskType, rideUserId,rideName,gameId,orderNo);
    }

    @GetMapping("/helpTakeListExcel")
    @ApiOperation("订单导出")
    public void helpTakeListExcel(Integer status, String phone, String startTime, String endTime, Integer taskType,Long rideUserId,
                                  String rideName,Long gameId,String orderNo, HttpServletResponse response) throws Exception {
        ExcelData data = helpTakeService.helpTakeListExcel(status, phone, startTime, endTime, taskType, rideUserId,rideName,gameId,orderNo);
        ExportExcelUtils.exportExcel(response, "接单列表.xlsx", data);
    }

    @Login
    @ApiOperation("修改预约时间和备注")
    @PostMapping("/updateTimeAndRemarks")
    public Result updateTimeAndRemarks(Long helpOrderId, String deliveryTime, String remarks) {
        return helpOrderService.updateTimeAndRemarks(helpOrderId, deliveryTime, remarks);
    }

    @ApiOperation("剪辑需求订单统计")
    @GetMapping("/orderStatistics")
    public Result orderStatistics(Integer page, Integer limit, Long companyId, String phone, String userName, String startTime, String endTime) {
        return Result.success().put("data", helpTakeService.orderStatistics(page, limit,companyId,phone,userName,startTime,endTime));
    }

    @PostMapping("/adminDistributionOrder")
    @ApiOperation("转单")
    public Result adminDistributionOrder(Long orderId, Long userId) {
        return helpTakeService.adminDistributionOrder(orderId, userId);
    }

    @GetMapping("/selectOrdersCountStatisticsByYear")
    @ApiOperation("订单数量统计")
    public Result selectOrdersCountStatisticsByYear(String startTime,String endTime){
        //总数量 1待接单 2进行中 3待验收 4已完成 5已取消 6重新拍
        List<Integer> ordersCountList=new ArrayList<>();
        List<Integer> ordersDaiShenHeCountList=new ArrayList<>();
        List<Integer> ordersDaiJieDanCountList=new ArrayList<>();
        List<Integer> ordersDaiSongDanCountList=new ArrayList<>();
        List<Integer> ordersYiWanChengCountList=new ArrayList<>();
        List<Integer> ordersYiQuXiaoCountList=new ArrayList<>();
        List<Integer> ordersChongFuPaiCountList=new ArrayList<>();
        List<String> year=new ArrayList<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar=Calendar.getInstance();
        Date parse = null;
        try {
            parse = simpleDateFormat.parse(startTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        calendar.setTime(parse);
        while (true){
            String dateTime = simpleDateFormat.format(calendar.getTime());
            //状态 1待接单 2进行中 3待验收 4已完成 5已取消 6重新拍
            //总订单数
            Integer ordersCount = helpOrderService.selectOrdersCountStatisticsByYear(1, dateTime, null);
            ordersCountList.add(ordersCount);
            //1待接单
            Integer ordersDaiShenHeCount = helpOrderService.selectOrdersCountStatisticsByYear(1, dateTime, 1);
            ordersDaiShenHeCountList.add(ordersDaiShenHeCount);
            //2进行中
            Integer ordersDaiJieDanCount = helpOrderService.selectOrdersCountStatisticsByYear(1, dateTime, 2);
            ordersDaiJieDanCountList.add(ordersDaiJieDanCount);
            //3待验收
            Integer ordersDaiSongDanCount = helpOrderService.selectOrdersCountStatisticsByYear(1, dateTime, 3);
            ordersDaiSongDanCountList.add(ordersDaiSongDanCount);
            //4已完成
            Integer ordersYiWanChengCount = helpOrderService.selectOrdersCountStatisticsByYear(1, dateTime, 4);
            ordersYiWanChengCountList.add(ordersYiWanChengCount);
            //5已取消
            Integer ordersYiQuXiaoCount = helpOrderService.selectOrdersCountStatisticsByYear(1, dateTime, 5);
            ordersYiQuXiaoCountList.add(ordersYiQuXiaoCount);
            //6重新拍
            Integer ordersChongFuPaiCount = helpOrderService.selectOrdersCountStatisticsByYear(1, dateTime, 6);
            ordersChongFuPaiCountList.add(ordersChongFuPaiCount);
            year.add(dateTime);
            if(dateTime.equals(endTime)){
                break;
            }
            calendar.add(Calendar.DATE,1);
        }
        Map<String,Object> result=new HashMap<>();
        result.put("ordersCountList",ordersCountList);
        result.put("ordersDaiShenHeCountList",ordersDaiShenHeCountList);
        result.put("ordersDaiJieDanCountList",ordersDaiJieDanCountList);
        result.put("ordersDaiSongDanCountList",ordersDaiSongDanCountList);
        result.put("ordersYiWanChengCountList",ordersYiWanChengCountList);
        result.put("ordersYiQuXiaoCountList",ordersYiQuXiaoCountList);
        result.put("ordersChongFuPaiCountList",ordersChongFuPaiCountList);
        result.put("year",year);
        return Result.success().put("data",result);
    }

    @ApiOperation("任务分析")
    @GetMapping("/taskAnalysis")
    public Result taskAnalysis(String time, Integer flag) {
        Integer helperOrderAllCount = helpTakeService.selectHelperOrderCount(time, flag, null);
        Integer helperOrderCompleteCount = helpTakeService.selectHelperOrderCount(time, flag, 4);
        BigDecimal helperOrderAllMoney= helpTakeService.selectHelperOrderMoney(time, flag, null);
        BigDecimal helperOrderCompleteMoney= helpTakeService.selectHelperOrderMoney(time, flag, 4);
        Map<String, Object> map = new HashMap<>();
        //需求服务总订单数
        map.put("helperOrderAllCount",helperOrderAllCount);
        //需求服务完成总数
        map.put("helperOrderCompleteCount",helperOrderCompleteCount);
        //需求服务总金额
        map.put("helperOrderAllMoney",helperOrderAllMoney.setScale(2,BigDecimal.ROUND_DOWN));
        //需求服务完成总金额
        map.put("helperOrderCompleteMoney",helperOrderCompleteMoney.setScale(2,BigDecimal.ROUND_DOWN));
        return Result.success().put("data", map);
    }

    @GetMapping("/selectOrdersStatistics")
    @ApiOperation("订单接单统计")
    public Result selectOrdersStatistics(String time, Integer flag) {
        //0待支付 1待接单 2进行中 3待验收 4已完成 5已取消 6重新拍
        Integer helpOrderDaiJieDanCount = helpOrderService.selectHelpOrderCountByStatusAndTime(time, flag, 1);
        Integer helpOrderJinXingZhongCount = helpOrderService.selectHelpOrderCountByStatusAndTime(time, flag, 2);
        Integer helpOrderDayYanShouCount = helpOrderService.selectHelpOrderCountByStatusAndTime(time, flag, 3);
        Integer helpOrderYiWanChengCount = helpOrderService.selectHelpOrderCountByStatusAndTime(time, flag, 4);
        Integer helpOrderYiQuXiaoCount = helpOrderService.selectHelpOrderCountByStatusAndTime(time, flag, 5);
        Integer helpOrderYiChongPaiCount = helpOrderService.selectHelpOrderCountByStatusAndTime(time, flag, 6);
        Double helpOrderMoney = helpOrderService.selectHelpOrderMoneyByStatusAndTime(time, flag, null);

        Map<String, Object> result = new HashMap<>();
        result.put("helpOrderDaiJieDanCount", helpOrderDaiJieDanCount);
        result.put("helpOrderJinXingZhongCount", helpOrderJinXingZhongCount);
        result.put("helpOrderDayYanShouCount", helpOrderDayYanShouCount);
        result.put("helpOrderYiWanChengCount", helpOrderYiWanChengCount);
        result.put("helpOrderYiQuXiaoCount", helpOrderYiQuXiaoCount);
        result.put("helpOrderYiChongPaiCount", helpOrderYiChongPaiCount);
        result.put("HelpOrderMoney", helpOrderMoney);
        return Result.success().put("data", result);
    }

    @GetMapping("/selectOrdersPayStatistics")
    @ApiOperation("订单支付统计")
    public Result selectOrdersPayStatistics(String time, Integer flag) {
        //收益统计，新增微信支付统计，支付宝支付统计，钱包支付统计，

        //万能任务 1零钱 2微信  3支付宝
        Double helpOrderLingQianMoney = helpOrderService.selectHelpOrderMoneyByStatusAndTime(time, flag, 1);
        Double helpOrderWxMoney = helpOrderService.selectHelpOrderMoneyByStatusAndTime(time, flag, 2);
        Double helpOrderZFBMoney = helpOrderService.selectHelpOrderMoneyByStatusAndTime(time, flag, 3);
        Map<String, Object> result = new HashMap<>();
        result.put("HelpOrderLingQianMoney", helpOrderLingQianMoney);
        result.put("HelpOrderWxMoney", helpOrderWxMoney);
        result.put("HelpOrderZFBMoney", helpOrderZFBMoney);
        return Result.success().put("data", result);
    }


}