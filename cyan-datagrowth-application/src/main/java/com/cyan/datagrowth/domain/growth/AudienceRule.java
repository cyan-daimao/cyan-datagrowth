package com.cyan.datagrowth.domain.growth;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.domain.growth.repository.AudienceRuleRepository;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人群包规则领域对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceRule {

    /** 主键ID */
    private String id;
    /** 人群包ID */
    private String audienceId;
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
    public AudienceRule save(AudienceRuleRepository repository) {
        if (audienceId == null || audienceId.isBlank()) {
            throw new BusinessException("人群包ID不能为空");
        }
        if (ruleJson == null || ruleJson.isBlank()) {
            throw new BusinessException("人群包规则不能为空");
        }
        return repository.save(this);
    }

    /**
     * 更新查询哈希
     *
     * @param queryHash 查询哈希
     * @param repository 规则仓储
     */
    public void updateQueryHash(String queryHash, AudienceRuleRepository repository) {
        this.queryHash = queryHash;
        repository.update(this);
    }
}
