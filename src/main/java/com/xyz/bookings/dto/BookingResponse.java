package com.xyz.bookings.dto;

import lombok.*;
import java.util.List;

@Data @Builder
public class BookingResponse {
    private Long bookingId;
    private Long showId;
    private List<Long> seatIds;
    private Double totalAmount;
    private Double discountAmount;
    private Double finalAmount;
    private String status;
    private String message;
}
