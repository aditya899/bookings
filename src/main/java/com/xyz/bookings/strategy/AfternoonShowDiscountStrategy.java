package com.xyz.bookings.strategy;

import com.xyz.bookings.entity.Show;
import org.springframework.stereotype.Component;
import java.time.LocalTime;
import java.util.List;

@Component
public class AfternoonShowDiscountStrategy implements DiscountStrategy {

    private static final LocalTime AFTERNOON_START = LocalTime.of(12, 0);
    private static final LocalTime AFTERNOON_END   = LocalTime.of(17, 0);

    @Override
    public double apply(List<Double> seatPrices, Show show) {
        LocalTime showTime = show.getShowTime();
        if (!showTime.isBefore(AFTERNOON_START) && showTime.isBefore(AFTERNOON_END)) {
            double total = seatPrices.stream().mapToDouble(Double::doubleValue).sum();
            return total * 0.20; // 20% off entire booking
        }
        return 0.0;
    }

    @Override
    public String getName() {
        return "AFTERNOON_SHOW_20_PERCENT";
    }
}
