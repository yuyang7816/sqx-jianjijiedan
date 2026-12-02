package com.sqx.modules.tbCoupon.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @description 劵包
 * @author fang
 * @date 2024-11-08
 */
@Data
public class TbCouponList implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * 劵包id
     */
    private Long tbCouponListId;

    /**
     * 劵包名称
     */
    private String tbCouponListName;

    /**
     * 售价
     */
    private BigDecimal price;

    /**
     * 原价
     */
    private BigDecimal oldPrice;

    /**
     * 图片
     */
    private String img;

    /**
     * 优惠券ids
     */
    private String couponIds;

    @TableField(exist = false)
    private List<TbCoupon> couponList;

    /**
     * 状态 1正常 2关闭
     */
    private Integer status;

    /**
     * 创建时间
     */
    private String createTime;

    public TbCouponList() {}
}
