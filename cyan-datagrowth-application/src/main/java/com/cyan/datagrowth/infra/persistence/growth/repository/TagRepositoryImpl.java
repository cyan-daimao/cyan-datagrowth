package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.Tag;
import com.cyan.datagrowth.domain.growth.repository.TagRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.TagMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 标签仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class TagRepositoryImpl implements TagRepository {

    /** 标签Mapper */
    private final TagMapper tagMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public Tag save(Tag tag) {
        TagDO d = growthInfraConvert.toTagDO(tag);
        tagMapper.insert(d);
        return growthInfraConvert.toTag(d);
    }

    @Override
    public Tag update(Tag tag) {
        TagDO d = growthInfraConvert.toTagDO(tag);
        tagMapper.updateById(d);
        return findById(tag.getId());
    }

    @Override
    public Tag findById(String id) {
        return growthInfraConvert.toTag(tagMapper.selectById(id));
    }

    @Override
    public Tag findByTagCode(String tagCode) {
        LambdaQueryWrapper<TagDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagDO::getTagCode, tagCode);
        wrapper.last("LIMIT 1");
        return growthInfraConvert.toTag(tagMapper.selectOne(wrapper));
    }

    @Override
    public List<Tag> list(String keyword) {
        LambdaQueryWrapper<TagDO> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(TagDO::getTagName, keyword);
        }
        wrapper.orderByDesc(TagDO::getUpdatedAt);
        return tagMapper.selectList(wrapper).stream()
                .map(growthInfraConvert::toTag)
                .toList();
    }
}
