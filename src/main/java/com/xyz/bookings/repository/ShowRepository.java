package com.xyz.bookings.repository;

import com.xyz.bookings.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("""
        SELECT s FROM Show s
        JOIN s.theatre t
        WHERE s.movie.id = :movieId
        AND t.city = :city
        AND s.showDate = :date
        AND s.status = 'ACTIVE'
    """)
    List<Show> findActiveShowsByMovieCityAndDate(
            @Param("movieId") Long movieId,
            @Param("city") String city,
            @Param("date") LocalDate date
            );
}
