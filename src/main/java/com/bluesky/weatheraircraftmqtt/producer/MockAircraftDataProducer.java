package com.bluesky.weatheraircraftmqtt.producer;
import com.bluesky.weatheraircraftmqtt.service.MqttMessageService;
import com.bluesky.weatheraircraftmqtt.service.WebSocketPushService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 模拟飞机姿态数据生成器（替代真实设备的MQTT消息发布）
 * 定时生成pitch（俯仰）、roll（横滚）、heading（航向）并发布到MQTT
 */
@Component
public class MockAircraftDataProducer {

    @Autowired
    private MqttMessageService mqttMessageService;

    @Autowired
    private WebSocketPushService webSocketPushService;

    private final Random random = new Random();
    private static final int PITCH_RANGE = 90;
    private static final int ROLL_RANGE = 180;
    private static final int HEADING_RANGE = 360;

    public MockAircraftDataProducer() {
        new Timer().scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                generateAndPublishAircraftData();
            }
        }, 1000, 200);
    }

    private void generateAndPublishAircraftData() {
        double pitch = random.nextDouble() * PITCH_RANGE * 2 - PITCH_RANGE;
        double roll = random.nextDouble() * ROLL_RANGE * 2 - ROLL_RANGE;
        double heading = random.nextDouble() * HEADING_RANGE;

        String data = String.format(
                "{\"pitch\": %.2f, \"roll\": %.2f, \"heading\": %.2f, \"timestamp\": %d}",
                pitch, roll, heading, System.currentTimeMillis()
        );

        // 发布到MQTT主题
        mqttMessageService.publish("aircraft/attitude", data);
    }
}
