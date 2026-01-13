package com.mohan.cartApp.service.pricing;

import com.mohan.cartApp.dto.LinePriceRequestDto;

public interface PricingRule {
    int priority();
    boolean supports(LinePriceRequestDto req);
    double price(LinePriceRequestDto req);
}
