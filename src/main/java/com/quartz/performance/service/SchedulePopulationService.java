package com.quartz.performance.service;

import java.util.List;
import com.quartz.performance.controller.dto.SchedulePopulationRequest;
import org.quartz.SchedulerException;
import org.springframework.stereotype.Service;

@Service
public class SchedulePopulationService {
	private final ScheduleService scheduleService;

	public SchedulePopulationService(ScheduleService scheduleService) {
		this.scheduleService = scheduleService;
	}

	public int populate(List<SchedulePopulationRequest> requests) throws SchedulerException {
		int created = 0;
		for (SchedulePopulationRequest request : requests) {
			String baseName = request.jobName() == null ? "" : request.jobName().trim();
			validateJob(request, baseName);

			for (int i = 1; i <= request.quantity(); i++) {
				String scheduleName = baseName + "_" + i;
				scheduleService.createJob(scheduleName, request.minute());
				created++;
			}
		}
		return created;
	}

	private void validateJob(SchedulePopulationRequest request, String baseName) {
		if (baseName.isEmpty()) {
			throw new IllegalArgumentException("jobName must not be empty");
		}
		if (request.minute() <= 0) {
			throw new IllegalArgumentException("minute must be greater than zero");
		}
		if (request.quantity() <= 0) {
			throw new IllegalArgumentException("quantity must be greater than zero");
		}
	}
}
