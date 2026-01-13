package com.mohan.cartApp.service.pricing;

import org.springframework.stereotype.Service;
import java.time.DayOfWeek;
import com.mohan.cartApp.dto.LinePriceRequestDto;
import com.mohan.cartApp.dto.PricingContextDto;

@Service
public class TuesdayDonutBogoRule implements PricingRule {
    private static final long DONUT_ID = 4L;

    @Override public int priority() { return 10; }

    @Override
    public boolean supports(LinePriceRequestDto req) {
        PricingContextDto d = req.getContext();
        return d != null
            && d.getDate() != null
            && d.getDate().getDayOfWeek() == DayOfWeek.TUESDAY
            && req.getTreat().getId() == DONUT_ID;
    }

    @Override
    public double price(LinePriceRequestDto req) {
        long qty = req.getQty();
        long charged = (qty / 2) + (qty % 2);
        return charged * req.getTreat().getPrice();
    }
}
