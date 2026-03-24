package com.xyz.bookings.dto;

import lombok.*;
import java.time.LocalTime;

@Data @Builder
public class TheatreShowResponse {
    private Long showId;
    private String theatreName;
    private String city;
    private String movieTitle;
    private LocalTime showTime;
    private Integer availableSeats;
}
