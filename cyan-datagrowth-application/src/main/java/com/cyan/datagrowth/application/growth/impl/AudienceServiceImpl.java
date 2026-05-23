package com.cyan.datagrowth.application.growth.impl;

import com.alibaba.fastjson2.JSON;
import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.application.growth.AudienceService;
import com.cyan.datagrowth.application.growth.bo.AudienceBO;
import com.cyan.datagrowth.application.growth.bo.AudienceTaskBO;
import com.cyan.datagrowth.application.growth.cmd.AudienceCreateCmd;
import com.cyan.datagrowth.application.growth.convert.GrowthAppConvert;
import com.cyan.datagrowth.domain.growth.Audience;
import com.cyan.datagrowth.domain.growth.AudienceRule;
import com.cyan.datagrowth.domain.growth.AudienceTask;
import com.cyan.datagrowth.domain.growth.repository.AudienceRepository;
import com.cyan.datagrowth.domain.growth.repository.AudienceRuleRepository;
import com.cyan.datagrowth.domain.growth.repository.AudienceTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * 人群包服务实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Service
@RequiredArgsConstructor
public class AudienceServiceImpl implements AudienceService {

    /** 人群包仓储 */
    private final AudienceRepository audienceRepository;
    /** 人群包规则仓储 */
    private final AudienceRuleRepository audienceRuleRepository;
    /** 人群包任务仓储 */
    private final AudienceTaskRepository audienceTaskRepository;
    /** 增长应用层转换器 */
    private final GrowthAppConvert growthAppConvert;
    /** 增长任务执行器 */
    private final GrowthTaskExecutor growthTaskExecutor;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AudienceBO create(AudienceCreateCmd cmd, String operator) {
        Audience audience = growthAppConvert.toAudience(cmd);
        audience.setCreateBy(operator);
        audience.setUpdateBy(operator);
        audience = audience.save(audienceRepository);

        AudienceRule rule = new AudienceRule();
        rule.setAudienceId(audience.getId());
        rule.setRuleJson(JSON.toJSONString(cmd.getSelection()));
        rule.setCreateBy(operator);
        rule.setUpdateBy(operator);
        rule = rule.save(audienceRuleRepository);

        AudienceTask task = createTask(audience.getId(), rule.getId(), operator);
        audience.markTaskSubmitted(task.getId(), audienceRepository);
        growthTaskExecutor.runAudienceTask(task.getId(), operator);
        return getById(audience.getId());
    }

    @Override
    public List<AudienceBO> list(String keyword) {
        return audienceRepository.list(keyword).stream()
                .map(this::assemble)
                .toList();
    }

    @Override
    public AudienceBO getById(String id) {
        Audience audience = audienceRepository.findById(id);
        if (audience == null) {
            throw new BusinessException("人群包不存在");
        }
        return assemble(audience);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AudienceBO run(String id, String operator) {
        Audience audience = audienceRepository.findById(id);
        if (audience == null) {
            throw new BusinessException("人群包不存在");
        }
        AudienceRule rule = audienceRuleRepository.findByAudienceId(id);
        if (rule == null) {
            throw new BusinessException("人群包规则不存在");
        }
        AudienceTask task = createTask(audience.getId(), rule.getId(), operator);
        audience.markTaskSubmitted(task.getId(), audienceRepository);
        growthTaskExecutor.runAudienceTask(task.getId(), operator);
        return getById(id);
    }

    /** 创建任务 */
    private AudienceTask createTask(String audienceId, String ruleId, String operator) {
        AudienceTask task = new AudienceTask();
        task.setAudienceId(audienceId);
        task.setRuleId(ruleId);
        task.setSnapshotId(UUID.randomUUID().toString().replace("-", ""));
        task.setCreateBy(operator);
        task.setUpdateBy(operator);
        return task.save(audienceTaskRepository);
    }

    /** 组装人群包BO */
    private AudienceBO assemble(Audience audience) {
        AudienceBO bo = growthAppConvert.toAudienceBO(audience);
        AudienceRule rule = audienceRuleRepository.findByAudienceId(audience.getId());
        if (rule != null) {
            bo.setRuleJson(rule.getRuleJson());
        }
        AudienceTask latestTask = audienceTaskRepository.findLatestByAudienceId(audience.getId());
        AudienceTaskBO taskBO = growthAppConvert.toAudienceTaskBO(latestTask);
        bo.setLatestTask(taskBO);
        return bo;
    }
}
