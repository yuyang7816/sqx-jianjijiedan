package com.sqx.modules.evaluate.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author wuchang
 * @since 2022-11-10
 */
@Data
public class SysEvaluate implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "evaluate_id", type = IdType.AUTO)
    private Long evaluateId;

    /**
     * 用户id(评分人)
     */
    private String userId;

    /**
     * 接单人id(被评分人)
     */
    private Long riderUserId;

    /**
     * 订单号
     */
    private String indentNumber;

    /**
     * 评价内容
     */
    private String evaluateMessage;

    /**
     * 评级 1:非常差 2:差 3:一般 4:满意 5:非常满意
     */
    private Integer satisfactionFlag;
    /**
     * 评价类型 1剪辑需求 2服务
     */
    private Integer evaluateType;
    /**
     * 服务id(仅在evaluateType=2时传参)
     */
    private Long orderTakingId;

    /**
     * 评价时间
     */
    private Date createTime;
    /**
     * 评价图片
     */
    private String evaluateImg;
    /**
     * 审核原因
     */
    private String remarks;
    /**
     * 0待审核 1审核通过 2审核不通过
     */
    private Integer status;
    /**
     * 评价人
     */
    @TableField(exist = false)
    private String userName;
    @TableField(exist = false)
    private String avatar;
    /**
     * 被评价人
     */
    @TableField(exist = false)
    private String riderUserName;
}
