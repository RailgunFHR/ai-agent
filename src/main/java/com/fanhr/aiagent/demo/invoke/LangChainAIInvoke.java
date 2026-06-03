package com.fanhr.aiagent.demo.invoke;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import org.springframework.context.annotation.Configuration;

/**
 * @Title: LangChainAIInvoke
 * @Package: com.fanhr.aiagent.demo.invoke
 * @Description:
 * @Author: Fanhr
 * @Date: 2026/6/3 21:19
 * @Version:1.0
 */
@Configuration
public class LangChainAIInvoke {
    //    调用阿里dashscop 百炼模型
    public static void main(String[] args) {
        QwenChatModel build = QwenChatModel.builder().apiKey(TestApikey.API_KEY).modelName("qwen-max").build();
        String chat = build.chat("我正在学习ai 编程");
        System.out.println("AI回复的结果" + chat);

    }
}

