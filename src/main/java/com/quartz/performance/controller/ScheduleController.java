package com.quartz.performance.controller;

import com.quartz.performance.controller.dto.SchedulePopulationRequest;
import com.quartz.performance.controller.dto.SchedulePopulationResponse;
import com.quartz.performance.service.SchedulePopulationService;
import com.quartz.performance.service.ScheduleService;
import java.util.List;
import org.quartz.SchedulerException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/schedules")
public class ScheduleController {
	private final SchedulePopulationService schedulePopulationService;
	private final ScheduleService scheduleService;

	public ScheduleController(SchedulePopulationService schedulePopulationService, ScheduleService scheduleService) {
		this.schedulePopulationService = schedulePopulationService;
		this.scheduleService = scheduleService;
	}

	@PostMapping("/populate")
	public SchedulePopulationResponse populate(@RequestBody List<SchedulePopulationRequest> jobs)
			throws SchedulerException {
		int created = schedulePopulationService.populate(jobs);
		return new SchedulePopulationResponse(created);
	}

	@PostMapping("/pause")
	public void pause() throws SchedulerException {
		scheduleService.pauseAll();
	}

	@PostMapping("/resume")
	public void resume() throws SchedulerException {
		scheduleService.resumeAll();
	}

	@PostMapping("/clear")
	public void clear() throws SchedulerException {
		scheduleService.deleteAllJobs();
	}
}
