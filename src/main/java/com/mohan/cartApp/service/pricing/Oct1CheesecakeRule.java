package com.mohan.cartApp.service.pricing;

import org.springframework.stereotype.Service;
import com.mohan.cartApp.dto.LinePriceRequestDto;
import com.mohan.cartApp.dto.PricingContextDto;

@Service
public class Oct1CheesecakeRule implements PricingRule {
    private static final long CHEESECAKE_ID = 2L;

    @Override public int priority() { return 10; }

    @Override
    public boolean supports(LinePriceRequestDto req) {
        PricingContextDto d = req.getContext();
        return d != null
            && d.getDate() != null
            && d.getDate().getMonthValue() == 10
            && d.getDate().getDayOfMonth() == 1
            && req.getTreat().getId() == CHEESECAKE_ID;
    }

    @Override
    public double price(LinePriceRequestDto req) {
        return req.getQty() * req.getTreat().getPrice() * 0.75;
    }
}
