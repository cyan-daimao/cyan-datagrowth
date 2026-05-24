package com.cyan.datagrowth.infra.persistence.growth.convert;

import com.cyan.arch.base.mapstruct.MapstructConvert;
import com.cyan.datagrowth.domain.growth.*;
import com.cyan.datagrowth.infra.persistence.growth.dos.*;
import org.mapstruct.Mapper;

/**
 * 增长基础设施层转换器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper(componentModel = "spring", uses = MapstructConvert.class)
public interface GrowthInfraConvert {

    /** 转换人群包DO */
    AudienceDO toAudienceDO(Audience audience);

    /** 转换人群包 */
    Audience toAudience(AudienceDO d);

    /** 转换人群包规则DO */
    AudienceRuleDO toAudienceRuleDO(AudienceRule rule);

    /** 转换人群包规则 */
    AudienceRule toAudienceRule(AudienceRuleDO d);

    /** 转换人群包任务DO */
    AudienceTaskDO toAudienceTaskDO(AudienceTask task);

    /** 转换人群包任务 */
    AudienceTask toAudienceTask(AudienceTaskDO d);

    /** 转换标签DO */
    TagDO toTagDO(Tag tag);

    /** 转换标签 */
    Tag toTag(TagDO d);

    /** 转换标签组DO */
    TagGroupDO toTagGroupDO(TagGroup group);

    /** 转换标签组 */
    TagGroup toTagGroup(TagGroupDO d);

    /** 转换标签值DO */
    TagValueDO toTagValueDO(TagValue value);

    /** 转换标签值 */
    TagValue toTagValue(TagValueDO d);

    /** 转换标签规则DO */
    TagRuleDO toTagRuleDO(TagRule rule);

    /** 转换标签规则 */
    TagRule toTagRule(TagRuleDO d);

    /** 转换标签任务DO */
    TagTaskDO toTagTaskDO(TagTask task);

    /** 转换标签任务 */
    TagTask toTagTask(TagTaskDO d);
}
