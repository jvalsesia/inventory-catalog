package com.github.jvalsesia.imbe.dto;

import java.math.BigDecimal;

public record ProductPayloadDto(String name, BigDecimal price, Integer quantityInStock) {
    
}
