package com.xyz.bookings.repository;

import com.xyz.bookings.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    long countByUserIdAndShowId(Long userId, Long showId);
}
