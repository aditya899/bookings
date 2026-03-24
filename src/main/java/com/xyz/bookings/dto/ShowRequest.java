package com.xyz.bookings.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ShowRequest {
    @NotNull private Long movieId;
    @NotNull private Long theatreId;
    @NotNull private LocalDate showDate;
    @NotNull private LocalTime showTime;
}
