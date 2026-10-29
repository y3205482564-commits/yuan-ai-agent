package cn.iocoder.cloud.yuanaiagent.demo.invoke;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;

/**
 * 对齐控制台「OpenAI 兼容」示例：用业务空间专属域名调 qwen3.8-27b。
 * 先跑这个排查网络 / Key；通了再回头看 DashScope MultiModalConversation。
 */
public class CompatibleModeAiInvoke {

    private static final String BASE_URL =
            "https://llm-bxtuoymbriwv4gzy.cn-beijing.maas.aliyuncs.com/compatible-mode/v1";

    public static void main(String[] args) {
        String url = BASE_URL + "/chat/completions";

        JSONObject body = new JSONObject();
        body.set("model", "qwen3.8-max");

        JSONArray messages = new JSONArray();
        JSONObject user = new JSONObject();
        user.set("role", "user");
        user.set("content", "你是谁？用一句话介绍自己。");
        messages.add(user);
        body.set("messages", messages);

        // 与控制台示例一致；若不支持可删掉这行再试
        body.set("enable_thinking", false);

        System.out.println("请求地址：" + url);
        System.out.println("Key 前缀：" + TestApiKey.API_KEY.substring(0, 6) + "****");

        HttpResponse response = HttpRequest.post(url)
                .header("Authorization", "Bearer " + TestApiKey.API_KEY)
                .header("Content-Type", "application/json")
                .body(body.toString())
                .timeout(60_000)
                .execute();

        System.out.println("HTTP 状态码：" + response.getStatus());
        System.out.println("响应内容：");
        System.out.println(response.body());
    }
}
