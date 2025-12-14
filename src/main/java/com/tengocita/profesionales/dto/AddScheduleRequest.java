package com.tengocita.profesionales.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class AddScheduleRequest {
    private List<LocalDateTime> fechas;
}