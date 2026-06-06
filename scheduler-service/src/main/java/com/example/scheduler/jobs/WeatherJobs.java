package com.example.scheduler.jobs;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherJobs {

    // Simple heartbeat job to demonstrate scheduling without external calls
    @Scheduled(fixedDelayString = "PT15M", initialDelayString = "PT10S")
    public void heartbeat() {
        System.out.println("[scheduler] Heartbeat job executed.");
    }

    // 9 AM every day
    @Scheduled(cron = "0 0 9 * * *")
    public void sendReminders() {
        System.out.println("[scheduler] 9am reminder job executed.");
    }
}
