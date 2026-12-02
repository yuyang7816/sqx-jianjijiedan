package com.sqx.modules.tbCoupon.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author www.javacoder.top
 * @since 2022-11-18
 */
@Mapper
public interface TbCouponDao extends BaseMapper<TbCoupon> {

    IPage<TbCoupon> getCouponPageList(Page<TbCoupon> pages,String couponName,Integer isEnable,Integer couponType);

}
