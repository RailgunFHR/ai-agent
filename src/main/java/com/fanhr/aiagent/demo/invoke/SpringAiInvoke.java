package com.fanhr.aiagent.demo.invoke;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * @Title: SpringAiInvoke
 * @Package: com.fanhr.aiagent.demo.invoke
 * @Description:
 * @Author: Fanhr
 * @Date: 2026/6/1 21:42
 * @Version:1.0
 */
@Component
public class SpringAiInvoke implements CommandLineRunner {
    @Resource
    private ChatModel dashScopeChatModel;

    @Override
    public void run(String... args) throws Exception {
        AssistantMessage assistantMessage = dashScopeChatModel.call(new Prompt("你好我正在学习AI项目")).getResult().getOutput();
        System.out.println("模型输出：" + assistantMessage);
    }
}
