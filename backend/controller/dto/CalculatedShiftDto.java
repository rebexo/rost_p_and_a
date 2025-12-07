package org.roster.backend.controller.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Data
public class CalculatedShiftDto {
    private String title; // z.B. "Frühschicht (Kasse 1)"
    //private LocalDate date;
    //private LocalTime startTime;
    //private LocalTime endTime;

    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    private UUID baseShiftId;
}