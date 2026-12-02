package com.sqx.modules.fixedClassify.entity;

import com.baomidou.mybatisplus.annotation.*;

import lombok.Data;


import javax.persistence.OrderBy;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Data
@TableName("fixed_classify")
public class FixedClassify implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 分类id
     */
    @TableId(type = IdType.INPUT)
    private Long classifyId;
    /**
     * 父id
     */
    private Long parentId;
    /**
     * 分类名称
     * where过滤条件(优先级低于new QueryWrapper())
     */
    @TableField(condition = "%s LIKE CONCAT('%%',#{%s},'%%')")
    private String classifyName;
    /**
     * 价格
     */
    private BigDecimal money;
    /**
     * 是否启用  0不启用 1启用
     */
    private Integer isEnable;

    /**
     * 排序
     */
    private Integer sort;
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
    /**
     * 悬赏最低价
     */
    private BigDecimal minOfferMoney;
    /**
     * 报价最低价
     */
    private BigDecimal minQuoteMoney;

    /**
     * 师傅任务最低价格
     */
    private BigDecimal minMasterMoney;

    /**
     * 图片
     */
    private String img;

    /**
     * 类型 1视频 2图片
     */
    private Integer type;

    @TableField(exist = false)
    private List<FixedClassify> children;

    @TableField(exist = false)
    private Long userId;


}
