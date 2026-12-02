package com.sqx.modules.task.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.task.entity.HelpOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.HashMap;

/**
 * @author fang
 * @date 2021/1/6
 */
@Mapper
public interface HelpOrderDao extends BaseMapper<HelpOrder> {

    IPage<HelpOrder> selectNewHelpOrderList(Page<HelpOrder> page, Long gameId, String latitude, String longitude, Integer sort,
                                            Integer taskType, String classifyId, Long userId,String title,Integer status);

    IPage<HelpOrder> selectStatusHelpOrder(Page<HelpOrder> page,@Param("phone") String phone,@Param("content") String content,@Param("status") Integer status,
                                           Long gameId,Integer taskType,String orderNo);

    IPage<HelpOrder> selectCreateHelpOrder(@Param("pages") Page<HelpOrder> pages, @Param("status") Integer status, @Param("userId") Long userId,
                                           @Param("gameId") Long gameId);

    Integer selectOrdersCountStatisticsByYear(Integer flag,String time,Integer status);

    Integer selectHelpCountByUserIdAndRiderUserId(Long userId,Long riderUserId);

    Integer selectHelpOrderCountByStatusAndTime(@Param("time")String time,@Param("flag") Integer flag,@Param("state") Integer state);

    Double selectHelpOrderMoneyByStatusAndTime(@Param("time")String time,@Param("flag") Integer flag,@Param("payWay") Integer payWay);


}
