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
 * 出库记录表
 * </p>
 *
 * @author sc
 * @since 2026-02-28
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("material_out")
public class MaterialOut implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 出库ID
     */
    @TableId(value = "out_id", type = IdType.AUTO)
    private Integer outId;

    /**
     * 物品ID
     */
    @TableField("material_id")
    private Integer materialId;

    /**
     * 出库数量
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
     * 出库时间
     */
    @TableField("out_time")
    private LocalDateTime outTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
