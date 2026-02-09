package com.bluesky.weatheraircraftmqtt.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AircraftData {

    // 飞机标识
    private String aircraftId;

    // 姿态数据
    private Double pitch;      // 俯仰角（度）
    private Double roll;       // 横滚角（度）
    private Double yaw;        // 偏航角（度）

    // 位置数据
    private Double latitude;   // 纬度
    private Double longitude;  // 经度
    private Double altitude;   // 高度（米）

    // 气象数据
    private Double temperature;   // 温度（℃）
    private Double pressure;      // 气压（hPa）
    private Double humidity;      // 湿度（%）
    private Double windSpeed;     // 风速（m/s）
    private Double windDirection; // 风向（度）

    // 时间戳
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private LocalDateTime timestamp;

    // 数据质量
    private Integer quality;

    // 飞行状态
    private FlightStatus status;

    public enum FlightStatus {
        NORMAL,
        TAKEOFF,
        LANDING,
        CRUISING,
        CLIMBING,
        DESCENDING
    }
}