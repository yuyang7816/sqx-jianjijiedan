package com.sqx.modules.bidding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.bidding.dao.HelpBiddingDao;
import com.sqx.modules.bidding.entity.HelpBidding;
import com.sqx.modules.bidding.service.HelpBiddingService;
import com.sqx.modules.task.entity.HelpOrder;
import com.sqx.modules.task.entity.HelpTake;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HelpBiddingServiceImpl  extends ServiceImpl<HelpBiddingDao, HelpBidding> implements HelpBiddingService {
    @Autowired
    private HelpBiddingDao helpBiddingDao;


    @Override
    public List<HelpBidding> getOfferUserList(Long helperId,Long userId) {
        return helpBiddingDao.getOfferUserList(helperId,userId);

    }
}
