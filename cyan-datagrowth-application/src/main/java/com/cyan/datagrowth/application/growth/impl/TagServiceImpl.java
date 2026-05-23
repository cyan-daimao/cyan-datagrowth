package com.cyan.datagrowth.application.growth.impl;

import com.alibaba.fastjson2.JSON;
import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.application.growth.TagService;
import com.cyan.datagrowth.application.growth.bo.TagBO;
import com.cyan.datagrowth.application.growth.bo.TagTaskBO;
import com.cyan.datagrowth.application.growth.cmd.TagCreateCmd;
import com.cyan.datagrowth.application.growth.convert.GrowthAppConvert;
import com.cyan.datagrowth.domain.growth.Tag;
import com.cyan.datagrowth.domain.growth.TagRule;
import com.cyan.datagrowth.domain.growth.TagTask;
import com.cyan.datagrowth.domain.growth.repository.TagRepository;
import com.cyan.datagrowth.domain.growth.repository.TagRuleRepository;
import com.cyan.datagrowth.domain.growth.repository.TagTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * 标签服务实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    /** 标签仓储 */
    private final TagRepository tagRepository;
    /** 标签规则仓储 */
    private final TagRuleRepository tagRuleRepository;
    /** 标签任务仓储 */
    private final TagTaskRepository tagTaskRepository;
    /** 增长应用层转换器 */
    private final GrowthAppConvert growthAppConvert;
    /** 增长任务执行器 */
    private final GrowthTaskExecutor growthTaskExecutor;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TagBO create(TagCreateCmd cmd, String operator) {
        if (tagRepository.findByTagCode(cmd.getTagCode()) != null) {
            throw new BusinessException("标签编码已存在");
        }
        Tag tag = growthAppConvert.toTag(cmd);
        tag.setCreateBy(operator);
        tag.setUpdateBy(operator);
        tag = tag.save(tagRepository);

        TagRule rule = new TagRule();
        rule.setTagId(tag.getId());
        rule.setRuleJson(JSON.toJSONString(cmd.getSelection()));
        rule.setCreateBy(operator);
        rule.setUpdateBy(operator);
        rule = rule.save(tagRuleRepository);

        TagTask task = createTask(tag.getId(), rule.getId(), operator);
        tag.markTaskSubmitted(task.getId(), tagRepository);
        growthTaskExecutor.runTagTask(task.getId(), operator);
        return getById(tag.getId());
    }

    @Override
    public List<TagBO> list(String keyword) {
        return tagRepository.list(keyword).stream()
                .map(this::assemble)
                .toList();
    }

    @Override
    public TagBO getById(String id) {
        Tag tag = tagRepository.findById(id);
        if (tag == null) {
            throw new BusinessException("标签不存在");
        }
        return assemble(tag);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TagBO run(String id, String operator) {
        Tag tag = tagRepository.findById(id);
        if (tag == null) {
            throw new BusinessException("标签不存在");
        }
        TagRule rule = tagRuleRepository.findByTagId(id);
        if (rule == null) {
            throw new BusinessException("标签规则不存在");
        }
        TagTask task = createTask(tag.getId(), rule.getId(), operator);
        tag.markTaskSubmitted(task.getId(), tagRepository);
        growthTaskExecutor.runTagTask(task.getId(), operator);
        return getById(id);
    }

    /** 创建任务 */
    private TagTask createTask(String tagId, String ruleId, String operator) {
        TagTask task = new TagTask();
        task.setTagId(tagId);
        task.setRuleId(ruleId);
        task.setSnapshotId(UUID.randomUUID().toString().replace("-", ""));
        task.setCreateBy(operator);
        task.setUpdateBy(operator);
        return task.save(tagTaskRepository);
    }

    /** 组装标签BO */
    private TagBO assemble(Tag tag) {
        TagBO bo = growthAppConvert.toTagBO(tag);
        TagRule rule = tagRuleRepository.findByTagId(tag.getId());
        if (rule != null) {
            bo.setRuleJson(rule.getRuleJson());
        }
        TagTask latestTask = tagTaskRepository.findLatestByTagId(tag.getId());
        TagTaskBO taskBO = growthAppConvert.toTagTaskBO(latestTask);
        bo.setLatestTask(taskBO);
        return bo;
    }
}
