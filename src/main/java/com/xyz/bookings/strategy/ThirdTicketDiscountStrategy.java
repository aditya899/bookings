package com.xyz.bookings.strategy;

import com.xyz.bookings.entity.Show;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ThirdTicketDiscountStrategy implements DiscountStrategy {

    @Override
    public double apply(List<Double> seatPrices, Show show) {
        if (seatPrices.size() >= 3) {
            // 50% discount on the 3rd ticket (index 2)
            return seatPrices.get(2) * 0.50;
        }
        return 0.0;
    }

    @Override
    public String getName() {
        return "THIRD_TICKET_50_PERCENT";
    }
}
