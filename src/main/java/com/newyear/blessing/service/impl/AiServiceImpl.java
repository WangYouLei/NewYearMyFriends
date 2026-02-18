package com.newyear.blessing.service.impl;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import com.newyear.blessing.service.AiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Service
@Slf4j
public class AiServiceImpl implements AiService {

    @Value("${dashscope.api-key:}")
    private String apiKey;

    private final Random random = new Random();

    private final List<String> blessings = Arrays.asList(
        "马年大吉，祝你马到成功，前程似锦！",
        "马年如意，祝你一马当先，万事顺遂！",
        "马年吉祥，祝你龙马精神，身体健康！",
        "马年快乐，祝你马不停蹄，事业腾飞！",
        "马年兴旺，祝你春风得意，幸福美满！",
        "马年如意，祝你万马奔腾，好运连连！",
        "马年安康，祝你快马加鞭，梦想成真！",
        "马年顺遂，祝你马到功成，心想事成！",
        "马年吉祥，祝你策马扬鞭，大展宏图！",
        "马年喜庆，祝你马跃千里，步步高升！"
    );

    @Override
    public String generateShortBlessing(String name) {
        log.info("生成简短祝福语 - 姓名: {}", name);
        return blessings.get(random.nextInt(blessings.size()));
    }

    @Override
    public String generateBlessingForExistingUser(String nickname) {
        log.info("为已存在用户生成祝福语 - 昵称: {}", nickname);
        
        if (apiKey == null || apiKey.isEmpty()) {
            log.warn("千问API Key未配置，使用预设祝福语");
            return blessings.get(random.nextInt(blessings.size()));
        }
        
        try {
            return generateWithQianwen(nickname);
        } catch (Exception e) {
            log.error("千问模型调用失败，使用预设祝福语: {}", e.getMessage());
            return blessings.get(random.nextInt(blessings.size()));
        }
    }

    private String generateWithQianwen(String nickname) throws NoApiKeyException, ApiException, InputRequiredException {
        Generation gen = new Generation();
        
        String prompt;
        if (nickname != null && !nickname.trim().isEmpty()) {
            prompt = String.format(
                "请为%s生成一条马年新年祝福语，要求：1. 长度控制在50字左右；2. 语气亲切温暖；3. 包含马年元素；4. 直接输出祝福语，不要有其他内容。",
                nickname
            );
        } else {
            prompt = "请生成一条马年新年祝福语，要求：1. 长度控制在50字左右；2. 语气亲切温暖；3. 包含马年元素；4. 直接输出祝福语，不要有其他内容。";
        }
        
        Message systemMsg = Message.builder()
            .role(Role.SYSTEM.getValue())
            .content("你是一个新年祝福语生成助手，擅长创作温暖、有创意的新年祝福语。")
            .build();
            
        Message userMsg = Message.builder()
            .role(Role.USER.getValue())
            .content(prompt)
            .build();
        
        GenerationParam param = GenerationParam.builder()
            .model("qwen-turbo")
            .messages(Arrays.asList(systemMsg, userMsg))
            .apiKey(apiKey)
            .resultFormat(GenerationParam.ResultFormat.MESSAGE)
            .topP(0.8)
            .build();
        
        GenerationResult result = gen.call(param);
        
        if (result != null && result.getOutput() != null 
            && result.getOutput().getChoices() != null 
            && !result.getOutput().getChoices().isEmpty()) {
            return result.getOutput().getChoices().get(0).getMessage().getContent().trim();
        }
        
        return blessings.get(random.nextInt(blessings.size()));
    }
}
