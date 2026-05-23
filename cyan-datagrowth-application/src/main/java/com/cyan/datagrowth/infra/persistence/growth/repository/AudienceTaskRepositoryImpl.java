package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.AudienceTask;
import com.cyan.datagrowth.domain.growth.repository.AudienceTaskRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.AudienceTaskDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.AudienceTaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * 人群包任务仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class AudienceTaskRepositoryImpl implements AudienceTaskRepository {

    /** 人群包任务Mapper */
    private final AudienceTaskMapper audienceTaskMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public AudienceTask save(AudienceTask task) {
        AudienceTaskDO d = growthInfraConvert.toAudienceTaskDO(task);
        audienceTaskMapper.insert(d);
        return growthInfraConvert.toAudienceTask(d);
    }

    @Override
    public AudienceTask update(AudienceTask task) {
        AudienceTaskDO d = growthInfraConvert.toAudienceTaskDO(task);
        audienceTaskMapper.updateById(d);
        return findById(task.getId());
    }

    @Override
    public AudienceTask findById(String id) {
        return growthInfraConvert.toAudienceTask(audienceTaskMapper.selectById(id));
    }

    @Override
    public AudienceTask findLatestByAudienceId(String audienceId) {
        LambdaQueryWrapper<AudienceTaskDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AudienceTaskDO::getAudienceId, Long.parseLong(audienceId));
        wrapper.orderByDesc(AudienceTaskDO::getCreatedAt);
        wrapper.last("LIMIT 1");
        return growthInfraConvert.toAudienceTask(audienceTaskMapper.selectOne(wrapper));
    }
}
