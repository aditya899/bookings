package com.xyz.bookings.service;

import com.xyz.bookings.entity.Show;
import com.xyz.bookings.strategy.DiscountStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OfferService {

    private final List<DiscountStrategy> strategies;

    public double calculateBestDiscount(List<Double> seatPrices, Show show) {
        return strategies.stream()
                .mapToDouble(s -> s.apply(seatPrices, show))
                .max()
                .orElse(0.0);
    }
}
