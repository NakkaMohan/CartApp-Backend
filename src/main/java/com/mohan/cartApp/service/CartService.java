package com.mohan.cartApp.service;

import java.io.InputStream;
import java.util.List;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mohan.cartApp.dto.Products;
import com.mohan.cartApp.dto.Treat;
import com.mohan.cartApp.dto.CartRequestDto;
import com.mohan.cartApp.dto.CartItemDto;
import com.mohan.cartApp.dto.LinePriceRequestDto;
import com.mohan.cartApp.dto.PricingContextDto;
import com.mohan.cartApp.service.pricing.PricingRule;

import jakarta.annotation.PostConstruct;

@Service
public class CartService {
    private final ObjectMapper objectMapper;
    private final List<PricingRule> rules;
    private List<Treat> treats;
    private Map<Long, Treat> treatById;

    public CartService(List<PricingRule> rules, ObjectMapper objectMapper) {
        this.rules = rules.stream()
                .sorted(Comparator.comparingInt(PricingRule::priority))
                .toList();
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    public void loadTreats() {
        try (InputStream is = new ClassPathResource("products-data.json").getInputStream()) {
            Products response = objectMapper.readValue(is, Products.class);
            this.treats = response.getTreats();
            this.treatById = new HashMap<>();
            for (Treat t : treats) {
                treatById.put(t.getId(), t);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load products-data.json", e);
        }
    }

    public double calculateTotalPrice(CartRequestDto dto) {
        if (dto == null || dto.getCartItems() == null) return 0.0;
        PricingContextDto ctx = new PricingContextDto(dto.getDate());
        double total = 0.0;
        for (CartItemDto item : dto.getCartItems()) {
            Treat treat = treatById.get(item.getId());
            if (treat == null || item.getQty() <= 0) continue;
            LinePriceRequestDto req = new LinePriceRequestDto(treat, item.getQty(), ctx);
            for (PricingRule rule : rules) {
                if (rule.supports(req)) {
                    total += rule.price(req);
                    break;
                }
            }
        }
        return total;
    }

    public List<Treat> getTreats() {
        return treats;
    }
}
