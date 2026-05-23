package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.AudienceRule;
import com.cyan.datagrowth.domain.growth.repository.AudienceRuleRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.AudienceRuleDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.AudienceRuleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * 人群包规则仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class AudienceRuleRepositoryImpl implements AudienceRuleRepository {

    /** 人群包规则Mapper */
    private final AudienceRuleMapper audienceRuleMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public AudienceRule save(AudienceRule rule) {
        AudienceRuleDO d = growthInfraConvert.toAudienceRuleDO(rule);
        audienceRuleMapper.insert(d);
        return growthInfraConvert.toAudienceRule(d);
    }

    @Override
    public AudienceRule update(AudienceRule rule) {
        AudienceRuleDO d = growthInfraConvert.toAudienceRuleDO(rule);
        audienceRuleMapper.updateById(d);
        return findById(rule.getId());
    }

    @Override
    public AudienceRule findById(String id) {
        return growthInfraConvert.toAudienceRule(audienceRuleMapper.selectById(id));
    }

    @Override
    public AudienceRule findByAudienceId(String audienceId) {
        LambdaQueryWrapper<AudienceRuleDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AudienceRuleDO::getAudienceId, Long.parseLong(audienceId));
        wrapper.last("LIMIT 1");
        return growthInfraConvert.toAudienceRule(audienceRuleMapper.selectOne(wrapper));
    }
}
