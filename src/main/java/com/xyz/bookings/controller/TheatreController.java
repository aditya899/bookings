package com.xyz.bookings.controller;

import com.xyz.bookings.dto.TheatreShowResponse;
import com.xyz.bookings.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/theatres")
@RequiredArgsConstructor
public class TheatreController {

    private final ShowService showService;

    // READ: Browse theatres running a movie by city and date
    @GetMapping("/shows")
    public ResponseEntity<List<TheatreShowResponse>> getShows(
            @RequestParam Long movieId,
            @RequestParam String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return ResponseEntity.ok(showService.getShowsByMovieAndCity(movieId, city, date));
    }
}
