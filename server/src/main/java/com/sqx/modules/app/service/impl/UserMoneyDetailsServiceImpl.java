package com.sqx.modules.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserMoneyDetailsDao;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import org.springframework.stereotype.Service;

@Service
public class UserMoneyDetailsServiceImpl extends ServiceImpl<UserMoneyDetailsDao, UserMoneyDetails> implements UserMoneyDetailsService {

    @Override
    public Result queryUserMoneyDetails(Integer page, Integer limit, Long userId,Integer classify,Integer type) {
        IPage<UserMoneyDetails> page1 = new Page(page, limit);
        QueryWrapper<UserMoneyDetails> queryWrapper = new QueryWrapper<>();

        if(classify!=null){
            queryWrapper.eq("user_id", userId);
            queryWrapper.eq("classify", classify);
            if(type!=null){
                queryWrapper.eq("type", type);
            }
        }else{
            queryWrapper.or(qw -> qw.eq("classify", 1).or(qw2 -> qw2.isNull("classify"))).and(qw3 -> qw3.eq("user_id", userId));
            if(type!=null){
                queryWrapper.and(qw4 -> qw4.eq("type", type));
            }
        }
        queryWrapper.orderByDesc("create_time");
        return Result.success().put("data", baseMapper.selectPage(page1, queryWrapper));
    }

    @Override
    public Double monthIncome(String date, Long userId) {
        return baseMapper.monthIncome(date,userId);
    }

    @Override
    public Double selectOrdersMoneyCountByUserId(Long userId,Integer type){
        return baseMapper.selectOrdersMoneyCountByUserId(userId, type);
    }

}
