package cn.iocoder.cloud.yuanaiagent.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LoveAppTest {

    @Resource
    private LoveApp loveApp;

    @Test
    void testChat() {
        String chatId = UUID.randomUUID().toString();
        // 第一轮：自我介绍
        String message = "你好，我是正在学 AI Agent 的程序员小源";
        String answer1 = loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer1);
        System.out.println("===== 第1轮 =====\n" + answer1);

        // 第二轮：抛出可被记忆的关键信息（对方昵称）
        message = "我在和女朋友约会，她的昵称是「星河」，最近总觉得聊天越来越少，想让她更有安全感";
        String answer2 = loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer2);
        System.out.println("===== 第2轮 =====\n" + answer2);

        // 第三轮：验证多轮记忆是否生效（必须能回忆出「星河」）
        message = "我女朋友的昵称是什么？刚才跟你说过，帮我回忆一下";
        String answer3 = loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer3);
        System.out.println("===== 第3轮（看这里有没有「星河」）=====\n" + answer3);
        Assertions.assertTrue(answer3.contains("星河"), "多轮记忆未生效：第3轮回复里没有「星河」");
    }


    @Test
    void doChatWithReport() {
        String chatId = UUID.randomUUID().toString();
        String message = "你好，我是小源，和女朋友星河聊天变少，想让她更有安全感";
        LoveApp.LoveReport loveReport = loveApp.doChatWithReport(message, chatId);
        Assertions.assertNotNull(loveReport);
    }
}
