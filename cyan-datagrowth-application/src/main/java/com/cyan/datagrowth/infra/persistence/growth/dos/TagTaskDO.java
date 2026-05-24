package com.cyan.datagrowth.infra.persistence.growth.dos;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签任务DO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
@TableName("growth_tag_task")
public class TagTaskDO {
    /** 主键ID */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;
    /** 标签ID */
    @TableField("tag_id")
    private Long tagId;
    /** 标签值ID */
    @TableField("tag_value_id")
    private Long tagValueId;
    /** 规则ID */
    @TableField("rule_id")
    private Long ruleId;
    /** 快照ID */
    @TableField("snapshot_id")
    private String snapshotId;
    /** 查询特征哈希 */
    @TableField("query_hash")
    private String queryHash;
    /** 状态 */
    @TableField("status")
    private String status;
    /** 预估SQL */
    @TableField("count_sql")
    private String countSql;
    /** 成员SQL */
    @TableField("member_sql")
    private String memberSql;
    /** 结果人数 */
    @TableField("result_count")
    private Long resultCount;
    /** 失败原因 */
    @TableField("error_message")
    private String errorMessage;
    /** 开始时间 */
    @TableField("started_at")
    private LocalDateTime startedAt;
    /** 完成时间 */
    @TableField("finished_at")
    private LocalDateTime finishedAt;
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
