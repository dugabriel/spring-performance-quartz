package com.quartz.performance.controller.dto;

public record SchedulePopulationRequest(String jobName, int minute, int quantity) {
}
