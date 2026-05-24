package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.TagValue;
import com.cyan.datagrowth.domain.growth.repository.TagValueRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.TagValueDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.TagValueMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 标签值仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class TagValueRepositoryImpl implements TagValueRepository {

    /** 标签值Mapper */
    private final TagValueMapper tagValueMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public TagValue save(TagValue value) {
        TagValueDO d = growthInfraConvert.toTagValueDO(value);
        tagValueMapper.insert(d);
        return growthInfraConvert.toTagValue(d);
    }

    @Override
    public TagValue findById(String id) {
        return growthInfraConvert.toTagValue(tagValueMapper.selectById(id));
    }

    @Override
    public TagValue findByTagIdAndValueCode(String tagId, String valueCode) {
        LambdaQueryWrapper<TagValueDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagValueDO::getTagId, Long.parseLong(tagId));
        wrapper.eq(TagValueDO::getValueCode, valueCode);
        wrapper.last("LIMIT 1");
        return growthInfraConvert.toTagValue(tagValueMapper.selectOne(wrapper));
    }

    @Override
    public List<TagValue> listByTagId(String tagId) {
        LambdaQueryWrapper<TagValueDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagValueDO::getTagId, Long.parseLong(tagId));
        wrapper.orderByDesc(TagValueDO::getDefaultValue);
        wrapper.orderByDesc(TagValueDO::getUpdatedAt);
        return tagValueMapper.selectList(wrapper).stream()
                .map(growthInfraConvert::toTagValue)
                .toList();
    }
}
