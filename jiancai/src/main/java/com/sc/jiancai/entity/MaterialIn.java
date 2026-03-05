package com.sc.jiancai.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * <p>
 * 入库记录表
 * </p>
 *
 * @author sc
 * @since 2026-02-28
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("material_in")
public class MaterialIn implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 入库ID
     */
    @TableId(value = "in_id", type = IdType.AUTO)
    private Integer inId;

    /**
     * 物品ID
     */
    @TableField("material_id")
    private Integer materialId;

    /**
     * 入库数量
     */
    @TableField("quantity")
    private Integer quantity;

    /**
     * 仓库ID
     */
    @TableField("warehouse_id")
    private Integer warehouseId;

    /**
     * 操作人ID
     */
    @TableField("operator_id")
    private Integer operatorId;

    /**
     * 入库时间
     */
    @TableField("in_time")
    private LocalDateTime inTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
