package com.mohan.cartApp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LinePriceRequestDto {
    private Treat treat;
    private long qty;
    private PricingContextDto context;
}
