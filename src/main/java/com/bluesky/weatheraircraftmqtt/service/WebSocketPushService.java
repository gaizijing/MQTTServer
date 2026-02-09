package com.bluesky.weatheraircraftmqtt.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WebSocket消息推送服务
 */
@Service
public class WebSocketPushService {

    @Autowired
    private SimpMessagingTemplate simpMessagingTemplate;
    /**
     * 根据航线ID推送消息
     */
    public void pushMqttMessage(String routeId, String message) {
        // 推送至特定航线的主题
        simpMessagingTemplate.convertAndSend("/topic/mqtt", message);
    }

}
