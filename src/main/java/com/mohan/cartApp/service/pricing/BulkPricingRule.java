package com.mohan.cartApp.service.pricing;

import com.mohan.cartApp.dto.LinePriceRequestDto;
import org.springframework.stereotype.Service;

@Service
public class BulkPricingRule implements PricingRule {
    @Override public int priority() { return 50; }

    @Override
    public boolean supports(LinePriceRequestDto req) {
        var bulk = req.getTreat().getBulkPricing();
        return bulk != null && req.getQty() >= bulk.getAmount();
    }

    @Override
    public double price(LinePriceRequestDto req) {
        var bulk = req.getTreat().getBulkPricing();
        double unit = req.getTreat().getPrice();
        long qty = req.getQty();
        long sets = qty / bulk.getAmount();
        long rem  = qty % bulk.getAmount();
        return sets * bulk.getTotalPrice() + rem * unit;
    }
}
