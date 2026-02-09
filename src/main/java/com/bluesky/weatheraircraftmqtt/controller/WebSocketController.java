package com.bluesky.weatheraircraftmqtt.controller;

import com.bluesky.weatheraircraftmqtt.config.MqttConfig;
import com.bluesky.weatheraircraftmqtt.entities.RouteMessage;
import com.bluesky.weatheraircraftmqtt.producer.MockAircraftDataProducer;
import com.bluesky.weatheraircraftmqtt.service.WebSocketPushService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;



/**

 * 1、发送rid到平台

 * 2、订阅该航线主题ws aircraft/attitude

 * 3、获取到航信得信息发送到isim weather/data

 * 4、获取到姿态信息 aircraft/attitude

 */
@RestController
public class WebSocketController {

    @Autowired
    private WebSocketPushService webSocketPushService;

    /**
     * 处理前端发送的航线ID
     */
    @MessageMapping("/route")
    public void handleRouteId(RouteMessage routeMessage, Principal principal) {
        String routeId = routeMessage.getRouteId();
        String userId = routeMessage.getUserId(); // 或从其他方式获取用户标识
        System.out.println("用户 " + userId + " 订阅航线: " + routeId);
    }
}
