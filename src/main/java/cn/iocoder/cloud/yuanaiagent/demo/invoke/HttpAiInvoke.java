package cn.iocoder.cloud.yuanaiagent.demo.invoke;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;

/**
 * HTTP 接入（对齐教程意图）。
 * <p>
 * 旧版教程 URL 是公网 {@code text-generation/generation} + {@code qwen-plus}，
 * 对免费多模态 {@code qwen3.8-max} 会 url error / AccessDenied。
 * 故改为业务空间 OpenAI 兼容接口（与 {@link CompatibleModeAiInvoke} 同通道）。
 */
public class HttpAiInvoke {

    private static final String URL =
            "https://llm-bxtuoymbriwv4gzy.cn-beijing.maas.aliyuncs.com/compatible-mode/v1/chat/completions";

    public static void main(String[] args) {
        JSONObject body = new JSONObject();
        body.set("model", "qwen3.8-max");

        JSONArray messages = new JSONArray();
        JSONObject system = new JSONObject();
        system.set("role", "system");
        system.set("content", "You are a helpful assistant.");
        messages.add(system);

        JSONObject user = new JSONObject();
        user.set("role", "user");
        user.set("content", "你是谁？");
        messages.add(user);
        body.set("messages", messages);
        body.set("enable_thinking", false);

        HttpResponse response = HttpRequest.post(URL)
                .header("Authorization", "Bearer " + TestApiKey.API_KEY)
                .header("Content-Type", "application/json")
                .body(body.toString())
                .timeout(60_000)
                .execute();

        if (response.isOk()) {
            System.out.println("请求成功，响应内容：");
            System.out.println(response.body());
        } else {
            System.out.println("请求失败，状态码：" + response.getStatus());
            System.out.println("响应内容：" + response.body());
        }
    }
}
