package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.TagRule;
import com.cyan.datagrowth.domain.growth.repository.TagRuleRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagRuleDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.TagRuleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * 标签规则仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class TagRuleRepositoryImpl implements TagRuleRepository {

    /** 标签规则Mapper */
    private final TagRuleMapper tagRuleMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public TagRule save(TagRule rule) {
        TagRuleDO d = growthInfraConvert.toTagRuleDO(rule);
        tagRuleMapper.insert(d);
        return growthInfraConvert.toTagRule(d);
    }

    @Override
    public TagRule update(TagRule rule) {
        TagRuleDO d = growthInfraConvert.toTagRuleDO(rule);
        tagRuleMapper.updateById(d);
        return findById(rule.getId());
    }

    @Override
    public TagRule findById(String id) {
        return growthInfraConvert.toTagRule(tagRuleMapper.selectById(id));
    }

    @Override
    public TagRule findByTagId(String tagId) {
        LambdaQueryWrapper<TagRuleDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagRuleDO::getTagId, Long.parseLong(tagId));
        wrapper.last("LIMIT 1");
        return growthInfraConvert.toTagRule(tagRuleMapper.selectOne(wrapper));
    }
}
