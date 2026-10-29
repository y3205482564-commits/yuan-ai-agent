package cn.iocoder.cloud.yuanaiagent.demo.invoke;

import com.alibaba.dashscope.aigc.multimodalconversation.MultiModalConversation;
import com.alibaba.dashscope.aigc.multimodalconversation.MultiModalConversationParam;
import com.alibaba.dashscope.aigc.multimodalconversation.MultiModalConversationResult;
import com.alibaba.dashscope.common.MultiModalMessage;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import com.alibaba.dashscope.exception.UploadFileException;
import com.alibaba.dashscope.utils.Constants;
import com.alibaba.dashscope.utils.JsonUtils;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 对齐教程：system + user 角色纯文本调用。
 * qwen3.8-max 是多模态模型，Generation 会报 url error，必须用 MultiModalConversation；
 * content 只放 text，不传图片，省 Token。
 */
public class SdkAiInvoke {

    static {
        Constants.baseHttpApiUrl =
                "https://llm-bxtuoymbriwv4gzy.cn-beijing.maas.aliyuncs.com/api/v1";
    }

    private static final String MODEL = "qwen3.8-max";

    public static MultiModalConversationResult callWithMessage()
            throws ApiException, NoApiKeyException, UploadFileException {
        MultiModalConversation conv = new MultiModalConversation();

        MultiModalMessage systemMsg = MultiModalMessage.builder()
                .role(Role.SYSTEM.getValue())
                .content(Collections.singletonList(textPart("You are a helpful assistant.")))
                .build();
        MultiModalMessage userMsg = MultiModalMessage.builder()
                .role(Role.USER.getValue())
                .content(Collections.singletonList(textPart("你是谁？")))
                .build();

        MultiModalConversationParam param = MultiModalConversationParam.builder()
                .apiKey(TestApiKey.API_KEY)
                .model(MODEL)
                .messages(Arrays.asList(systemMsg, userMsg))
                .build();

        return conv.call(param);
    }

    private static Map<String, Object> textPart(String text) {
        Map<String, Object> part = new HashMap<>();
        part.put("text", text);
        return part;
    }

    public static void main(String[] args) {
        try {
            MultiModalConversationResult result = callWithMessage();
            System.out.println(JsonUtils.toJson(result));
            System.out.println("回复：" + result.getOutput().getChoices().get(0)
                    .getMessage().getContent().get(0).get("text"));
        } catch (ApiException | NoApiKeyException | UploadFileException e) {
            System.err.println("An error occurred while calling the generation service: "
                    + e.getMessage());
        }
    }
}
