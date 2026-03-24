package com.xyz.bookings.controller;

import com.xyz.bookings.dto.ShowRequest;
import com.xyz.bookings.entity.*;
import com.xyz.bookings.service.ShowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/shows")
@RequiredArgsConstructor
public class ShowController {

    private final ShowService showService;

    @PostMapping
    public ResponseEntity<Show> createShow(@Valid @RequestBody ShowRequest request) {
        return ResponseEntity.ok(showService.createShow(request));
    }

    @PutMapping("/{showId}")
    public ResponseEntity<Show> updateShow(@PathVariable Long showId,
                                           @Valid @RequestBody ShowRequest request) {
        return ResponseEntity.ok(showService.updateShow(showId, request));
    }

    @DeleteMapping("/{showId}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long showId) {
        showService.deleteShow(showId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{showId}/seats")
    public ResponseEntity<Void> allocateSeats(
            @PathVariable Long showId,
            @RequestParam List<String> seatNumbers,
            @RequestParam Seat.SeatType type,
            @RequestParam Double price
    ) {
        showService.allocateSeats(showId, seatNumbers, type, price);
        return ResponseEntity.ok().build();
    }
}
