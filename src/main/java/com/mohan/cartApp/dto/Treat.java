package com.mohan.cartApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Treat {
	
	private Long id;
	
	private String name;
	
	@JsonProperty("imageURL")
    private String url;
	
	private Double price;
	
	private BulkPricing bulkPricing;

}
