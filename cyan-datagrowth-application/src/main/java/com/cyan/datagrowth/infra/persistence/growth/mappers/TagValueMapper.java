package com.cyan.datagrowth.infra.persistence.growth.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagValueDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 标签值Mapper
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper
public interface TagValueMapper extends BaseMapper<TagValueDO> {
}
