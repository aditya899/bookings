package com.xyz.bookings.strategy;

import com.xyz.bookings.entity.Show;
import java.util.List;

public interface DiscountStrategy {
    double apply(List<Double> seatPrices, Show show);
    String getName();
}
