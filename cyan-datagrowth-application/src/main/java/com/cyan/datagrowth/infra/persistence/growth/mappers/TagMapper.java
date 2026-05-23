package com.cyan.datagrowth.infra.persistence.growth.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 标签Mapper
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper
public interface TagMapper extends BaseMapper<TagDO> {
}
