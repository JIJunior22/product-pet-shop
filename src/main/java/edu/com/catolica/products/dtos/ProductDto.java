package edu.com.catolica.products.dtos;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {

    private String description;
    private BigDecimal price;
    private String maker;
}
