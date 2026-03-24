package com.xyz.bookings.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seats")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatType type;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    @Version  // Optimistic locking to prevent double-booking
    private Long version;

    private Double price;

    public enum SeatType { REGULAR, PREMIUM, VIP }
    public enum SeatStatus { AVAILABLE, LOCKED, BOOKED }
}
