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
 * 库存盘点表
 * </p>
 *
 * @author sc
 * @since 2026-02-28
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("stock_check")
public class StockCheck implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 盘点ID
     */
    @TableId(value = "check_id", type = IdType.AUTO)
    private Integer checkId;

    /**
     * 物品ID
     */
    @TableField("material_id")
    private Integer materialId;

    /**
     * 仓库ID
     */
    @TableField("warehouse_id")
    private Integer warehouseId;

    /**
     * 系统库存
     */
    @TableField("system_stock")
    private Integer systemStock;

    /**
     * 实际库存
     */
    @TableField("actual_stock")
    private Integer actualStock;

    /**
     * 差异数量
     */
    @TableField("difference")
    private Integer difference;

    /**
     * 盘点人ID
     */
    @TableField("checker_id")
    private Integer checkerId;

    /**
     * 盘点时间
     */
    @TableField("check_time")
    private LocalDateTime checkTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
