package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.TagTask;
import com.cyan.datagrowth.domain.growth.repository.TagTaskRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagTaskDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.TagTaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * 标签任务仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class TagTaskRepositoryImpl implements TagTaskRepository {

    /** 标签任务Mapper */
    private final TagTaskMapper tagTaskMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public TagTask save(TagTask task) {
        TagTaskDO d = growthInfraConvert.toTagTaskDO(task);
        tagTaskMapper.insert(d);
        return growthInfraConvert.toTagTask(d);
    }

    @Override
    public TagTask update(TagTask task) {
        TagTaskDO d = growthInfraConvert.toTagTaskDO(task);
        tagTaskMapper.updateById(d);
        return findById(task.getId());
    }

    @Override
    public TagTask findById(String id) {
        return growthInfraConvert.toTagTask(tagTaskMapper.selectById(id));
    }

    @Override
    public TagTask findLatestByTagId(String tagId) {
        LambdaQueryWrapper<TagTaskDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagTaskDO::getTagId, Long.parseLong(tagId));
        wrapper.orderByDesc(TagTaskDO::getCreatedAt);
        wrapper.last("LIMIT 1");
        return growthInfraConvert.toTagTask(tagTaskMapper.selectOne(wrapper));
    }
}
