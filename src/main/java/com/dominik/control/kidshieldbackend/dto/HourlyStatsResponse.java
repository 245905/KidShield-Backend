package com.dominik.control.kidshieldbackend.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HourlyStatsResponse {

    private Long date;
    private Integer hour;
    private Long totalTime;
    private String packageName;
}
