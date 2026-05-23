package com.cyan.datagrowth.infra.persistence.growth.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagRuleDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 标签规则Mapper
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper
public interface TagRuleMapper extends BaseMapper<TagRuleDO> {
}
