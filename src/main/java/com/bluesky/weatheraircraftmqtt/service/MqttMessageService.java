package com.bluesky.weatheraircraftmqtt.service;
import jakarta.annotation.Resource;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Service;


/**
 * MQTT 消息发布服务
 */
@Service
public class MqttMessageService {

    // 注入发布消息的通道（对应配置类中的 mqttOutboundChannel）
    @Resource(name = "mqttOutputChannel")
    private MessageChannel mqttOutputChannel;

    /**
     * 发布MQTT消息
     * @param topic 消息主题
     * @param payload 消息内容
     */
    public void publish(String topic, String payload) {
        // 构建消息并发送到通道
        mqttOutputChannel.send(MessageBuilder.withPayload(payload)
                .setHeader("mqtt_topic", topic) // 指定发布的主题
                .setHeader("mqtt_qos", 1) // 指定QoS（可覆盖默认值）
                .setHeader("mqtt_retained", false) // 是否保留消息
                .build());
        System.out.println("发布MQTT消息 -> 主题：" + topic + "，内容：" + payload);
    }
}