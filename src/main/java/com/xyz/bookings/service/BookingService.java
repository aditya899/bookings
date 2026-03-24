package com.xyz.bookings.service;

import com.xyz.bookings.dto.BookingRequest;
import com.xyz.bookings.dto.BookingResponse;
import com.xyz.bookings.entity.*;
import com.xyz.bookings.exception.BookingException;
import com.xyz.bookings.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final OfferService offerService;

    @Transactional
    public BookingResponse bookTickets(BookingRequest request) {
        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new BookingException("Show not found"));

        // Fetch and lock available seats (Optimistic locking via @Version)
        List<Seat> seats = seatRepository.findAvailableSeatsByIds(request.getSeatIds());

        if (seats.size() != request.getSeatIds().size()) {
            throw new BookingException("One or more seats are no longer available");
        }

        // Calculate pricing
        List<Double> prices = seats.stream().map(Seat::getPrice).collect(Collectors.toList());
        double total = prices.stream().mapToDouble(Double::doubleValue).sum();
        double discount = offerService.calculateBestDiscount(prices, show);
        double finalAmount = total - discount;

        // Mark seats as BOOKED
        seats.forEach(s -> s.setStatus(Seat.SeatStatus.BOOKED));
        seatRepository.saveAll(seats);

        // Persist booking
        Booking booking = Booking.builder()
                .userId(request.getUserId())
                .show(show)
                .seatIds(request.getSeatIds())
                .totalAmount(total)
                .discountAmount(discount)
                .finalAmount(finalAmount)
                .status(Booking.BookingStatus.CONFIRMED)
                .bookedAt(LocalDateTime.now())
                .build();

        booking = bookingRepository.save(booking);

        return BookingResponse.builder()
                .bookingId(booking.getId())
                .showId(show.getId())
                .seatIds(request.getSeatIds())
                .totalAmount(total)
                .discountAmount(discount)
                .finalAmount(finalAmount)
                .status("CONFIRMED")
                .message("Booking successful!")
                .build();
    }

    // WRITE: Bulk booking
    @Transactional
    public List<BookingResponse> bulkBook(List<BookingRequest> requests) {
        return requests.stream()
                .map(this::bookTickets)
                .collect(Collectors.toList());
    }

    // WRITE: Cancel booking
    @Transactional
    public BookingResponse cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingException("Booking not found"));

        // Release seats
        List<Seat> seats = seatRepository.findAllById(booking.getSeatIds());
        seats.forEach(s -> s.setStatus(Seat.SeatStatus.AVAILABLE));
        seatRepository.saveAll(seats);

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        return BookingResponse.builder()
                .bookingId(bookingId)
                .status("CANCELLED")
                .message("Booking cancelled successfully")
                .build();
    }

    // WRITE: Bulk cancellation
    @Transactional
    public List<BookingResponse> bulkCancel(List<Long> bookingIds) {
        return bookingIds.stream()
                .map(this::cancelBooking)
                .collect(Collectors.toList());
    }
}
