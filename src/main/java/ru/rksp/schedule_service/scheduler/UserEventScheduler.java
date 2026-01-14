package ru.rksp.schedule_service.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.rksp.schedule_service.service.EventsSyncService;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserEventScheduler {

    private final EventsSyncService service;

    @Scheduled(cron = "${app.scheduler.cron}")
    public void run() {
        try {
            service.syncOnce();
        } catch (Exception e) {
            log.error("[scheduler] ERROR", e);
        }
    }
}
