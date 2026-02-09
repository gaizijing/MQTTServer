package com.bluesky.weatheraircraftmqtt.controller;
import com.bluesky.weatheraircraftmqtt.service.MqttMessageService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * MQTT 测试控制器
 */
@RestController
public class MqttTestController {

    @Resource
    private MqttMessageService mqttMessageService;

    /**
     * 发布MQTT消息的测试接口
     * @param topic 主题
     * @param content 内容
     * @return 提示信息
     */
    @GetMapping("/mqtt/publish")
    public String publishMessage(
            @RequestParam(defaultValue = "test/topic") String topic,
            @RequestParam(defaultValue = "Hello Spring Boot MQTT!") String content) {
        mqttMessageService.publish(topic, content);
        return "消息发布成功！主题：" + topic + "，内容：" + content;
    }
}