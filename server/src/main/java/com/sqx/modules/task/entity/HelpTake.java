package com.sqx.modules.task.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.app.entity.UserEntity;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * help_take
 *
 * @author fang 2021-01-07
 */
@Data
@TableName("help_take")
public class HelpTake implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 接单id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单id
     */
    private Long orderId;

    /**
     * 用户id(或企业用户id)
     */
    private Long userId;

    /**
     * 实际收益
     */
    private BigDecimal money;

    /**
     * 一级收益
     */
    private BigDecimal zhiMoney;

    /**
     * 一级用户
     */
    private Long zhiUserId;

    /**
     * 二级收益
     */
    private BigDecimal feiMoney;

    /**
     * 二级用户
     */
    private Long feiUserId;

    /**
     * 一级收益
     */
    private BigDecimal zhiMasterMoney;

    /**
     * 一级用户
     */
    private Long zhiMasterUserId;

    /**
     * 二级收益
     */
    private BigDecimal feiMasterMoney;

    /**
     * 二级用户
     */
    private Long feiMasterUserId;

    /**
     * 平台收益
     */
    private BigDecimal pingMoney;

    /**
     * 状态  1已接单 2待审核 3已完成 4已取消 5重新拍
     */
    private Integer status;

    /**
     * 接单时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 完成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /**
     * 1悬赏 2报价 3一口价
     */
    private Integer taskType;

    /**
     * 视频
     */
    private String videoUrl;

    /**
     * 图片
     */
    private String imageUrl;

    /**
     * 用户重新拍原因
     */
    private String userAuditContent;

    @TableField(exist = false)
    private UserEntity user;


}
