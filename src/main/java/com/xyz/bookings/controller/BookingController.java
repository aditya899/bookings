package com.xyz.bookings.controller;

import com.xyz.bookings.dto.*;
import com.xyz.bookings.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponse> book(@Valid @RequestBody BookingRequest request) {
        return ResponseEntity.ok(bookingService.bookTickets(request));
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<BookingResponse>> bulkBook(@RequestBody List<BookingRequest> requests) {
        return ResponseEntity.ok(bookingService.bulkBook(requests));
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<BookingResponse> cancel(@PathVariable Long bookingId) {
        return ResponseEntity.ok(bookingService.cancelBooking(bookingId));
    }

    @DeleteMapping("/bulk")
    public ResponseEntity<List<BookingResponse>> bulkCancel(@RequestBody List<Long> bookingIds) {
        return ResponseEntity.ok(bookingService.bulkCancel(bookingIds));
    }
}
