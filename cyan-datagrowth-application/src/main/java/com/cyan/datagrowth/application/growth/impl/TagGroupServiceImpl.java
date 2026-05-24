package com.cyan.datagrowth.application.growth.impl;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.application.growth.TagGroupService;
import com.cyan.datagrowth.application.growth.bo.TagGroupBO;
import com.cyan.datagrowth.application.growth.cmd.TagGroupCreateCmd;
import com.cyan.datagrowth.application.growth.convert.GrowthAppConvert;
import com.cyan.datagrowth.domain.growth.TagGroup;
import com.cyan.datagrowth.domain.growth.repository.TagGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 标签组服务实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Service
@RequiredArgsConstructor
public class TagGroupServiceImpl implements TagGroupService {

    /** 标签组仓储 */
    private final TagGroupRepository tagGroupRepository;
    /** 增长应用层转换器 */
    private final GrowthAppConvert growthAppConvert;

    @Override
    public TagGroupBO create(TagGroupCreateCmd cmd, String operator) {
        if (tagGroupRepository.findByGroupCode(cmd.getGroupCode()) != null) {
            throw new BusinessException("标签组编码已存在");
        }
        TagGroup group = growthAppConvert.toTagGroup(cmd);
        group.setCreateBy(operator);
        group.setUpdateBy(operator);
        return growthAppConvert.toTagGroupBO(group.save(tagGroupRepository));
    }

    @Override
    public List<TagGroupBO> list(String keyword) {
        return tagGroupRepository.list(keyword).stream()
                .map(growthAppConvert::toTagGroupBO)
                .toList();
    }
}
