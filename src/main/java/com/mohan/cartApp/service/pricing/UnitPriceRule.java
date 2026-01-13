package com.mohan.cartApp.service.pricing;

import org.springframework.stereotype.Service;
import com.mohan.cartApp.dto.LinePriceRequestDto;

@Service
public class UnitPriceRule implements PricingRule {
    @Override public int priority() { return 1000; }

    @Override public boolean supports(LinePriceRequestDto req) { return true; }

    @Override
    public double price(LinePriceRequestDto req) {
        return req.getQty() * req.getTreat().getPrice();
    }
}
