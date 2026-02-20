package com.quartz.performance.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ScheduleJob implements Job {
	private static final Logger logger = LoggerFactory.getLogger(ScheduleJob.class);

	private final Counter jobExecutionCounter;

	public ScheduleJob(MeterRegistry meterRegistry) {
		this.jobExecutionCounter = Counter.builder("quartz_jobs_executed_total")
			.register(meterRegistry);
	}

	@Override
	public void execute(JobExecutionContext context) throws JobExecutionException {
		jobExecutionCounter.increment();
		String scheduleName = context.getMergedJobDataMap().getString("scheduleName");
		logger.info("Executing schedule {}", scheduleName);
	}
}
