package ru.rksp.schedule_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import ru.rksp.schedule_service.dto.UserEventDto;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventsSyncService {

    private final RestClient dataClient;    // GET /events
    private final RestClient reportClient;  // POST /events

    public void syncOnce() {
        List<UserEventDto> events = dataClient.get()
                .uri("/events")
                .retrieve()
                .body(new ParameterizedTypeReference<List<UserEventDto>>() {});

        log.info("[scheduler] fetched {} events", events == null ? 0 : events.size());

        if (events == null || events.isEmpty()) return;

        reportClient.post()
                .uri("/events")
                .contentType(MediaType.APPLICATION_JSON)
                .body(events) // ВАЖНО: именно список => JSON массив
                .retrieve()
                .toBodilessEntity();

        log.info("[scheduler] sent {} events to report-service", events.size());
    }
}
