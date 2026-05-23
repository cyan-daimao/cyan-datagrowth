package com.cyan.datagrowth.infra.persistence.growth.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cyan.datagrowth.infra.persistence.growth.dos.AudienceTaskDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人群包任务Mapper
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper
public interface AudienceTaskMapper extends BaseMapper<AudienceTaskDO> {
}
