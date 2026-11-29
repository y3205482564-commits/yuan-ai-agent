package cn.iocoder.cloud.yuanaiagent.demo.invoke;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Spring AI Alibaba 调用（qwen3.8-max 多模态通道，本次只发纯文本省 Token）。
 * 取消下方 {@code @Component} 注释后，项目启动时会自动执行一次。
 */
//@Component
public class SpringAiAiInvoke implements CommandLineRunner {

    @Resource
    private ChatModel dashscopeChatModel;

    @Override
    public void run(String... args) {
        // 显式打开多模态开关；日常跟课可不传图片
        DashScopeChatOptions options = DashScopeChatOptions.builder()
                .withModel("qwen3.8-max-0902")
                .withMultiModel(true)
                .build();

        AssistantMessage output = dashscopeChatModel
                .call(new Prompt("你好，我是钟鸣", options))
                .getResult()
                .getOutput();
        System.out.println(output.getText());
    }
}
