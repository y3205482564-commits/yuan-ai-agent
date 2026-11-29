package cn.iocoder.cloud.yuanaiagent.demo.invoke;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * LangChain4j 门面调用。
 * <p>
 * 教程默认 {@code QwenChatModel} 走 DashScope {@code Generation}（非多模态）。
 * 免费模型 {@code qwen3.8-max} 会报 url error，故改用已验证的 OpenAI 兼容地址。
 * （与 {@link CompatibleModeAiInvoke} 同一通道，只是换了 LangChain4j 封装。）
 */
public class LangChainAiInvoke {

    private static final String BASE_URL =
            "https://llm-bxtuoymbriwv4gzy.cn-beijing.maas.aliyuncs.com/compatible-mode/v1";

    public static void main(String[] args) {
        ChatLanguageModel model = OpenAiChatModel.builder()
                .baseUrl(BASE_URL)
                .apiKey(TestApiKey.API_KEY)
                .modelName("qwen3.8-max-0902")
                .build();

        String answer = model.chat("我是学生钟天，正在学习这个ai-agent项目");
        System.out.println(answer);
    }
}
