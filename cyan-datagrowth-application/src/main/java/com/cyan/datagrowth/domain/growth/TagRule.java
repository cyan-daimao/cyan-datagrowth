package com.cyan.datagrowth.domain.growth;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.domain.growth.repository.TagRuleRepository;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签规则领域对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagRule {

    /** 主键ID */
    private String id;
    /** 标签ID */
    private String tagId;
    /** 标签值ID */
    private String tagValueId;
    /** 规则JSON */
    private String ruleJson;
    /** 查询特征哈希 */
    private String queryHash;
    /** 创建人 */
    private String createBy;
    /** 修改人 */
    private String updateBy;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;

    /**
     * 保存规则
     *
     * @param repository 规则仓储
     * @return 规则
     */
    public TagRule save(TagRuleRepository repository) {
        if (tagId == null || tagId.isBlank()) {
            throw new BusinessException("标签ID不能为空");
        }
        if (tagValueId == null || tagValueId.isBlank()) {
            throw new BusinessException("标签值ID不能为空");
        }
        if (ruleJson == null || ruleJson.isBlank()) {
            throw new BusinessException("标签规则不能为空");
        }
        return repository.save(this);
    }

    /**
     * 更新查询哈希
     *
     * @param queryHash 查询哈希
     * @param repository 规则仓储
     */
    public void updateQueryHash(String queryHash, TagRuleRepository repository) {
        this.queryHash = queryHash;
        repository.update(this);
    }
}
