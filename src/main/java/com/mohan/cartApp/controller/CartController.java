package com.mohan.cartApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.mohan.cartApp.dto.CartRequestDto;
import com.mohan.cartApp.dto.Treat;
import com.mohan.cartApp.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // POST /cart/total expects CartRequestDto with 'date' and 'cartItems' fields
    @PostMapping("/total")
    public ResponseEntity<Double> getTotalPrice(@RequestBody CartRequestDto cartRequestDto) {
        double total = cartService.calculateTotalPrice(cartRequestDto);
        return ResponseEntity.ok(total);
    }

    @GetMapping("/products")
    public ResponseEntity<List<Treat>> getAllProducts() {
        return ResponseEntity.ok(cartService.getTreats());
    }
}
