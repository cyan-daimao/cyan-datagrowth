package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.TagGroup;
import com.cyan.datagrowth.domain.growth.repository.TagGroupRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagGroupDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.TagGroupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 标签组仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class TagGroupRepositoryImpl implements TagGroupRepository {

    /** 标签组Mapper */
    private final TagGroupMapper tagGroupMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public TagGroup save(TagGroup group) {
        TagGroupDO d = growthInfraConvert.toTagGroupDO(group);
        tagGroupMapper.insert(d);
        return growthInfraConvert.toTagGroup(d);
    }

    @Override
    public TagGroup findById(String id) {
        return growthInfraConvert.toTagGroup(tagGroupMapper.selectById(id));
    }

    @Override
    public TagGroup findByGroupCode(String groupCode) {
        LambdaQueryWrapper<TagGroupDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagGroupDO::getGroupCode, groupCode);
        wrapper.last("LIMIT 1");
        return growthInfraConvert.toTagGroup(tagGroupMapper.selectOne(wrapper));
    }

    @Override
    public List<TagGroup> list(String keyword) {
        LambdaQueryWrapper<TagGroupDO> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(TagGroupDO::getGroupName, keyword)
                    .or()
                    .like(TagGroupDO::getGroupCode, keyword);
        }
        wrapper.orderByDesc(TagGroupDO::getUpdatedAt);
        return tagGroupMapper.selectList(wrapper).stream()
                .map(growthInfraConvert::toTagGroup)
                .toList();
    }
}
