package com.sqx.modules.task.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.task.entity.HelpTake;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fang
 * @date 2021/1/7
 */
@Mapper
public interface HelpTakeDao extends BaseMapper<HelpTake> {

    IPage<Map<String,Object>> selectRunHelpOrder(@Param("page") Page<Map<String,Object>> page, @Param("status") Integer status,
                                                 @Param("taskType") Integer taskType, @Param("orderNo") String orderNo,
                                                 @Param("deliveryTime") String deliveryTime, @Param("userId") Long userId,
                                                 String content,String gameId);

    IPage<Map<String,Object>> selectRunHelpOrderList(Page<Map<String, Object>> page, @Param("status") Integer status, @Param("phone") String phone,
                                                     String startTime, String endTime, Integer taskType, Long rideUserId,String rideName,
                                                     Long gameId,String orderNo);

    IPage<Map<String, Object>> orderStatistics(@Param("pages") IPage<Map<String, Object>> pages, @Param("companyId") Long companyId, @Param("phone") String phone, @Param("userName") String userName, @Param("startTime") String startTime, @Param("endTime") String endTime);

    IPage<Map<String, Object>> getMyOfferOrder(IPage<Map<String, Object>> pages, Integer status,Long userId);

    List<Map<String, Object>> helpTakeListExcel( @Param("status") Integer status, @Param("phone") String phone, String startTime, String endTime, Integer taskType,
                                                 Long rideUserId,String rideName,Long gameId,String orderNo);

    Integer selectHelperOrderCount(String time, Integer flag, Integer status);

    BigDecimal selectHelperOrderMoney(String time, Integer flag, Integer status);

    Double selectOrdersMoneyCountByUserId(Long userId,Integer type);


}
