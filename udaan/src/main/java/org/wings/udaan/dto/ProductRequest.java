package org.wings.udaan.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    private String productName;
    private BigDecimal daam;
    private String uniqueCode;
}
