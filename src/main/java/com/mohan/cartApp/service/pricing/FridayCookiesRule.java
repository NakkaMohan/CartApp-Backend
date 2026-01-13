package com.mohan.cartApp.service.pricing;

import com.mohan.cartApp.dto.BulkPricing;
import com.mohan.cartApp.dto.LinePriceRequestDto;
import com.mohan.cartApp.dto.PricingContextDto;
import org.springframework.stereotype.Service;
import java.time.DayOfWeek;

@Service
public class FridayCookiesRule implements PricingRule {
    private static final long COOKIE_ID = 3L;

    @Override public int priority() { return 10; }

    @Override
    public boolean supports(LinePriceRequestDto req) {
        PricingContextDto d = req.getContext();
        return d != null
            && d.getDate() != null
            && d.getDate().getDayOfWeek() == DayOfWeek.FRIDAY
            && req.getTreat().getId() == COOKIE_ID
            && req.getQty() >= 8;
    }

    @Override
    public double price(LinePriceRequestDto req) {
        long qty = req.getQty();
        double unit = req.getTreat().getPrice();
        BulkPricing bulk = req.getTreat().getBulkPricing();
        long sets = qty / 8;
        long rem = qty % 8;
        double total = sets * 6.00;
        total += priceWithBulk(rem, unit, bulk);
        return total;
    }

    private double priceWithBulk(long qty, double unit, BulkPricing bulk) {
        if (qty <= 0) return 0.0;
        if (bulk == null || qty < bulk.getAmount()) return qty * unit;
        long sets = qty / bulk.getAmount();
        long rem = qty % bulk.getAmount();
        return sets * bulk.getTotalPrice() + rem * unit;
    }
}
