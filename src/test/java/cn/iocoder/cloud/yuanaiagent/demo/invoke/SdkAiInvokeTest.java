package cn.iocoder.cloud.yuanaiagent.demo.invoke;

import com.alibaba.dashscope.aigc.multimodalconversation.MultiModalConversationResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * 对齐教程：system + user 纯文本冒烟（真实请求百炼，少量 Token）。
 */
class SdkAiInvokeTest {

    @Test
    @DisplayName("MultiModalConversation：system/user 纯文本应返回非空回复")
    void callWithMessage_shouldReturnAssistantText() throws Exception {
        MultiModalConversationResult result = SdkAiInvoke.callWithMessage();

        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getOutput());
        Assertions.assertFalse(result.getOutput().getChoices().isEmpty());

        Object text = result.getOutput().getChoices().get(0).getMessage()
                .getContent().get(0).get("text");
        Assertions.assertNotNull(text);
        Assertions.assertFalse(text.toString().isBlank());

        System.out.println("模型回复：" + text);
    }
}
