package com.cyan.datagrowth.infra.persistence.growth.dos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签规则DO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
@TableName("growth_tag_rule")
public class TagRuleDO {
    /** 主键ID */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;
    /** 标签ID */
    @TableField("tag_id")
    private Long tagId;
    /** 标签值ID */
    @TableField("tag_value_id")
    private Long tagValueId;
    /** 规则JSON */
    @TableField("rule_json")
    private String ruleJson;
    /** 查询特征哈希 */
    @TableField("query_hash")
    private String queryHash;
    /** 创建人 */
    @TableField("create_by")
    private String createBy;
    /** 修改人 */
    @TableField("update_by")
    private String updateBy;
    /** 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;
    /** 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
    /** 删除时间 */
    @TableField("deleted_at")
    @TableLogic(value = "null", delval = "now()")
    private LocalDateTime deletedAt;
}
