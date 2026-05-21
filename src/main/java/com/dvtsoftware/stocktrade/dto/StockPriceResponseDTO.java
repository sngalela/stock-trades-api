package com.dvtsoftware.stocktrade.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StockPriceResponseDTO {
    private String symbol;
    private BigDecimal highest;
    private BigDecimal lowest;
    private String message;
}
