package com.sqx.modules.task.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.bidding.entity.HelpBidding;
import com.sqx.modules.task.entity.HelpOrder;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;

import java.math.BigDecimal;

public interface HelpOrderService extends IService<HelpOrder> {

    void choseUserOrder(HelpBidding bidding, HelpOrder helpOrder, TbCouponUser couponUser, BigDecimal payMoney);

    Result selectNewHelpOrderList(int page, int limit, Long gameId, String latitude, String longitude, Integer sort,
                                  Integer taskType, String classifyId, Long userId,String title,Integer status);

    HelpOrder selectHelpOrderById(Long helpOrderId, Long userId, Long userIds,String longitude,String latitude);

    Result selectCreateHelpOrder(int page,int limit,Integer status,Long userId,Long gameId);

    Result selectStatusHelpOrder(int page,int limit,String phone,String content,Integer status,Long gameId,Integer taskType,String orderNo);

    Result saveBody(HelpOrder helpOrder);

    Result adminSaveBody(HelpOrder helpOrder);

    Result updateHelpOrderById(HelpOrder helpOrder);

    Result updateHelpOrderByIds(HelpOrder helpOrder);

    boolean updateById(HelpOrder helpOrder);

    Result deleteById(Long id);

    Result outHelpOrder(Long id);

    Result choiceBidding(Long orderId, Long biddingId,Long couponId);

    Result updateTimeAndRemarks(Long helpOrderId, String deliveryTime, String remarks);

    Result payMoney(Long ordersId);

    Integer selectOrdersCountStatisticsByYear(Integer flag,String time,Integer status);

    Integer selectHelpCountByUserIdAndRiderUserId(Long userId,Long riderUserId);

    Integer selectHelpOrderCountByStatusAndTime(String time,Integer flag,Integer state);

    Double selectHelpOrderMoneyByStatusAndTime(String time,Integer flag,Integer payWay);


}
