package com.cyan.datagrowth.infra.persistence.growth.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagTaskDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 标签任务Mapper
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper
public interface TagTaskMapper extends BaseMapper<TagTaskDO> {
}
