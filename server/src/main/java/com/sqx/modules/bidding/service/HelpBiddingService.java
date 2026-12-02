package com.sqx.modules.bidding.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.modules.bidding.entity.HelpBidding;
import com.sqx.modules.task.entity.HelpOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface HelpBiddingService extends IService<HelpBidding> {
    List<HelpBidding> getOfferUserList(Long helperId,Long userId);
}
