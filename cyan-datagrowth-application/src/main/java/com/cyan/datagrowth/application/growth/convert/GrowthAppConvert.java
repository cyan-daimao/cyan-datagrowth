package com.cyan.datagrowth.application.growth.convert;

import com.cyan.arch.base.mapstruct.MapstructConvert;
import com.cyan.datagrowth.application.growth.bo.*;
import com.cyan.datagrowth.application.growth.cmd.AudienceCreateCmd;
import com.cyan.datagrowth.application.growth.cmd.TagCreateCmd;
import com.cyan.datagrowth.application.growth.cmd.TagGroupCreateCmd;
import com.cyan.datagrowth.domain.growth.*;
import org.mapstruct.Mapper;

/**
 * 增长应用层转换器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper(componentModel = "spring", uses = MapstructConvert.class)
public interface GrowthAppConvert {

    /** 转换人群包 */
    Audience toAudience(AudienceCreateCmd cmd);

    /** 转换人群包BO */
    AudienceBO toAudienceBO(Audience audience);

    /** 转换人群包任务BO */
    AudienceTaskBO toAudienceTaskBO(AudienceTask task);

    /** 转换标签 */
    Tag toTag(TagCreateCmd cmd);

    /** 转换标签BO */
    TagBO toTagBO(Tag tag);

    /** 转换标签任务BO */
    TagTaskBO toTagTaskBO(TagTask task);

    /** 转换标签组 */
    TagGroup toTagGroup(TagGroupCreateCmd cmd);

    /** 转换标签组BO */
    TagGroupBO toTagGroupBO(TagGroup group);

    /** 转换标签值BO */
    TagValueBO toTagValueBO(TagValue value);
}
