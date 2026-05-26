package com.cyan.datagrowth.infra.persistence.growth.dos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签DO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
@TableName("growth_tag")
public class TagDO {
    /** 主键ID */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;
    /** 标签组ID */
    @TableField("group_id")
    private Long groupId;
    /** 标签编码 */
    @TableField("tag_code")
    private String tagCode;
    /** 标签名称 */
    @TableField("tag_name")
    private String tagName;
    /** 标签描述 */
    @TableField("tag_desc")
    private String tagDesc;
    /** 实体类型 */
    @TableField("entity_type")
    private String entityType;
    /** 实体ID维度编码 */
    @TableField("entity_id_dim_code")
    private String entityIdDimCode;
    /** 实体ID物理字段名 */
    @TableField("entity_id_column")
    private String entityIdColumn;
    /** 状态 */
    @TableField("status")
    private String status;
    /** 最近任务ID */
    @TableField("latest_task_id")
    private Long latestTaskId;
    /** 最近快照ID */
    @TableField("latest_snapshot_id")
    private String latestSnapshotId;
    /** 最近命中人数 */
    @TableField("latest_count")
    private Long latestCount;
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
