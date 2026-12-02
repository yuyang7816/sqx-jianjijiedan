package com.sqx.modules.task.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.task.entity.HelpTake;
import com.sqx.modules.utils.excel.ExcelData;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface HelpTakeService extends IService<HelpTake> {

    Result selectRunHelpOrder(int page,int limit,Integer status,Integer taskType,String orderNo,
                              String deliveryTime,Long userId,String content,String gameId);

    Result selectRunHelpOrder(int page, int limit, Integer status, String phone, String startTime, String endTime,
                              Integer taskType, Long rideUserId,String rideName,Long gameId,String orderNo);


    HelpTake selectHelpTakeById(Long helpTakeId);

    Result saveBody(HelpTake helpTake);

    Result endHelpTake(Long id);

    Result endBidding(Long id);

    Result accomplishOrders( Long helpOrderId,Long userId,Integer admin);

    Result anewOrders(Long helpOrderId,Long userId,String userAuditContent);

    Result offerOrder(Long id, BigDecimal offerMoney,Integer userType, Long userId);

    Result uploadVideoUrlOrders(Long helpTakeId, Long userId, String videoUrl,String imageUrl);

    IPage<Map<String, Object>> orderStatistics(Integer page, Integer limit, Long companyId, String phone, String userName, String startTime, String endTime);

    IPage<Map<String, Object>> getMyOfferOrder(Integer page, Integer limit, Integer status,Long userId);

    Map<String ,Object> getCompanyOrderCount(Long userId);

    ExcelData helpTakeListExcel(Integer status, String phone, String startTime, String endTime, Integer taskType, Long rideUserId, String rideName,Long gameId,String orderNo);

    Result adminDistributionOrder(Long orderId, Long userId);

    Integer selectHelperOrderCount(String time, Integer flag, Integer status);

    BigDecimal selectHelperOrderMoney(String time, Integer flag, Integer status);

    Double selectOrdersMoneyCountByUserId(Long userId,Integer type);


}
