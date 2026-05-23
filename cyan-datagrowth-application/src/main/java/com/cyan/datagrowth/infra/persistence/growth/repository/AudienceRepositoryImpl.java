package com.cyan.datagrowth.infra.persistence.growth.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cyan.datagrowth.domain.growth.Audience;
import com.cyan.datagrowth.domain.growth.repository.AudienceRepository;
import com.cyan.datagrowth.infra.persistence.growth.convert.GrowthInfraConvert;
import com.cyan.datagrowth.infra.persistence.growth.dos.AudienceDO;
import com.cyan.datagrowth.infra.persistence.growth.mappers.AudienceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 人群包仓储实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Repository
@RequiredArgsConstructor
public class AudienceRepositoryImpl implements AudienceRepository {

    /** 人群包Mapper */
    private final AudienceMapper audienceMapper;
    /** 增长基础设施层转换器 */
    private final GrowthInfraConvert growthInfraConvert;

    @Override
    public Audience save(Audience audience) {
        AudienceDO d = growthInfraConvert.toAudienceDO(audience);
        audienceMapper.insert(d);
        return growthInfraConvert.toAudience(d);
    }

    @Override
    public Audience update(Audience audience) {
        AudienceDO d = growthInfraConvert.toAudienceDO(audience);
        audienceMapper.updateById(d);
        return findById(audience.getId());
    }

    @Override
    public Audience findById(String id) {
        return growthInfraConvert.toAudience(audienceMapper.selectById(id));
    }

    @Override
    public List<Audience> list(String keyword) {
        LambdaQueryWrapper<AudienceDO> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(AudienceDO::getAudienceName, keyword);
        }
        wrapper.orderByDesc(AudienceDO::getUpdatedAt);
        return audienceMapper.selectList(wrapper).stream()
                .map(growthInfraConvert::toAudience)
                .toList();
    }
}
