package com.cyan.datagrowth.infra.persistence.growth.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cyan.datagrowth.infra.persistence.growth.dos.AudienceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人群包Mapper
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper
public interface AudienceMapper extends BaseMapper<AudienceDO> {
}
