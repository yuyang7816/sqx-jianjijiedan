package com.sqx.modules.bidding.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.modules.bidding.entity.HelpBidding;
import com.sqx.modules.task.entity.HelpOrder;
import com.sqx.modules.task.entity.HelpTake;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HelpBiddingDao extends BaseMapper<HelpBidding> {
    List<HelpBidding> getOfferUserList(@Param("helperId") Long helperId, @Param("userId") Long userId);
}
