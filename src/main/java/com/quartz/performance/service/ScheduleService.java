package com.quartz.performance.service;

import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SimpleScheduleBuilder;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ScheduleService {
	private static final Logger logger = LoggerFactory.getLogger(ScheduleService.class);
	
	private static final String GROUP = "performance";
	private static final String TRIGGER_SUFFIX = "-trigger";

	private final Scheduler scheduler;

	public ScheduleService(Scheduler scheduler) {
		this.scheduler = scheduler;
	}

	public void createJob(String scheduleName, int minutes) throws SchedulerException {
		if (minutes <= 0) {
			throw new IllegalArgumentException("minutes must be greater than zero");
		}

		JobKey jobKey = JobKey.jobKey(scheduleName, GROUP);
		if (scheduler.checkExists(jobKey)) {
			scheduler.deleteJob(jobKey);
		}

		JobDetail jobDetail = org.quartz.JobBuilder.newJob(ScheduleJob.class)
			.withIdentity(jobKey)
			.usingJobData("scheduleName", scheduleName)
			.build();

		Trigger trigger = TriggerBuilder.newTrigger()
			.withIdentity(scheduleName + TRIGGER_SUFFIX, GROUP)
			.startNow()
			.withSchedule(SimpleScheduleBuilder.simpleSchedule()
				.withIntervalInMinutes(minutes)
				.repeatForever())
			.build();

		scheduler.scheduleJob(jobDetail, trigger);
		if (!scheduler.isStarted()) {
			scheduler.start();
		}
		logger.info("Scheduling job {} with trigger {}", jobDetail.getKey(), trigger.getKey());
	}

	public void deleteAllJobs() throws SchedulerException {
		logger.info("Deleting all jobs {}", scheduler.getCurrentlyExecutingJobs());
		scheduler.clear();
	}

	public void pauseAll() throws SchedulerException {
		logger.info("Pausing all jobs {}", scheduler.getCurrentlyExecutingJobs());
		scheduler.pauseAll();
	}

	public void resumeAll() throws SchedulerException {
		logger.info("Resuming all jobs {}", scheduler.getCurrentlyExecutingJobs());
		if (!scheduler.isStarted()) {
			scheduler.start();
		}
		scheduler.resumeAll();
	}
}
