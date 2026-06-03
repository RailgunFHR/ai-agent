package com.fanhr.aiagent.demo.invoke;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class HttpAiInvoker {

    private static final String BASE_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

    public static String callWithMessage() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "qwen-plus");

        // 构建 messages
        Map<String, String> systemMsg = new HashMap<>();
        systemMsg.put("role", "system");
        systemMsg.put("content", "You are a helpful assistant.");

        Map<String, String> userMsg = new HashMap<>();
        userMsg.put("role", "user");
        userMsg.put("content", "你是谁？");

        Map<String, Object> input = new HashMap<>();
        input.put("messages", Arrays.asList(systemMsg, userMsg));
        requestBody.put("input", input);

        // 构建 parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("result_format", "message");
        requestBody.put("parameters", parameters);

        try {
            HttpResponse response = HttpRequest.post(BASE_URL)
                    .header("Authorization", "Bearer " + TestApikey.API_KEY)
                    .header("Content-Type", "application/json")
                    .body(JSONUtil.toJsonStr(requestBody))
                    .timeout(60000)
                    .execute();

            String body = response.body();
            if (response.isOk()) {
                JSONObject jsonResult = JSONUtil.parseObj(body);
                String content = jsonResult
                        .getJSONObject("output")
                        .getJSONArray("choices")
                        .getJSONObject(0)
                        .getJSONObject("message")
                        .getStr("content");
                return content;
            } else {
                return "请求失败: " + body;
            }
        } catch (Exception e) {
            return "异常: " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        System.out.println("====================完整回复====================");
        System.out.println(callWithMessage());
    }
}