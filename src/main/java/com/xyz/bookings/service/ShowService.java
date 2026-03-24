package com.xyz.bookings.service;

import com.xyz.bookings.dto.ShowRequest;
import com.xyz.bookings.dto.TheatreShowResponse;
import com.xyz.bookings.entity.*;
import com.xyz.bookings.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final SeatRepository seatRepository;

    // READ: Browse theatres by movie, city, date
    public List<TheatreShowResponse> getShowsByMovieAndCity(Long movieId, String city, LocalDate date) {
        return showRepository.findActiveShowsByMovieCityAndDate(movieId, city, date)
                .stream()
                .map(show -> TheatreShowResponse.builder()
                        .showId(show.getId())
                        .theatreName(show.getTheatre().getName())
                        .city(show.getTheatre().getCity())
                        .movieTitle(show.getMovie().getTitle())
                        .showTime(show.getShowTime())
                        .availableSeats(seatRepository.countAvailableSeats(show.getId()))
                        .build())
                .collect(Collectors.toList());
    }

    // WRITE: Create show
    @Transactional
    public Show createShow(ShowRequest request) {
        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        Theatre theatre = theatreRepository.findById(request.getTheatreId())
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        Show show = Show.builder()
                .movie(movie)
                .theatre(theatre)
                .showDate(request.getShowDate())
                .showTime(request.getShowTime())
                .status(Show.ShowStatus.ACTIVE)
                .build();

        return showRepository.save(show);
    }

    // WRITE: Update show
    @Transactional
    public Show updateShow(Long showId, ShowRequest request) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));
        show.setShowDate(request.getShowDate());
        show.setShowTime(request.getShowTime());
        return showRepository.save(show);
    }

    // WRITE: Delete (cancel) show
    @Transactional
    public void deleteShow(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));
        show.setStatus(Show.ShowStatus.CANCELLED);
        showRepository.save(show);
    }

    // WRITE: Allocate seat inventory
    @Transactional
    public void allocateSeats(Long showId, List<String> seatNumbers, Seat.SeatType type, Double price) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        List<Seat> seats = seatNumbers.stream()
                .map(num -> Seat.builder()
                        .show(show)
                        .seatNumber(num)
                        .type(type)
                        .status(Seat.SeatStatus.AVAILABLE)
                        .price(price)
                        .build())
                .collect(Collectors.toList());

        seatRepository.saveAll(seats);
    }
}
