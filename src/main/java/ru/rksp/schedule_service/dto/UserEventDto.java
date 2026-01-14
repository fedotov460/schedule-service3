package ru.rksp.schedule_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

public record UserEventDto(
        @JsonProperty("eventType") String eventType,
        @JsonProperty("eventTime") OffsetDateTime eventTime
) {}
