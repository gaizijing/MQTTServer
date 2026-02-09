package com.bluesky.weatheraircraftmqtt.entities;

import lombok.Data;

// 在 RouteMessage 类中添加 userId 字段
@Data
public class RouteMessage {
    private String routeId;
    private String userId;  // 新增 userId 字段
}

