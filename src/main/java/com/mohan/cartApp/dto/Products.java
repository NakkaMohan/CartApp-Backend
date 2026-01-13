package com.mohan.cartApp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Products {

	private List<Treat> treats;

    public List<Treat> getTreats() {
        return treats;
    }

}
