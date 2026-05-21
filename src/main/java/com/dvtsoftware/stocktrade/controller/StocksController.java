package com.dvtsoftware.stocktrade.controller;

import com.dvtsoftware.stocktrade.dto.StockPriceResponseDTO;
import com.dvtsoftware.stocktrade.dto.TradeDTO;
import com.dvtsoftware.stocktrade.service.TradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StocksController {

    private final TradeService tradeService;

    @GetMapping("/{stockSymbol}/price")
    public ResponseEntity<StockPriceResponseDTO> getPriceStats(
            @PathVariable("stockSymbol") String stockSymbol,
            @RequestParam("start") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam("end") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {

        LocalDateTime startDateTime = start.atStartOfDay();
        LocalDateTime endDateTime = end.atTime(LocalTime.MAX);

        List<TradeDTO> trades = tradeService.getTradesInDateRange(stockSymbol, startDateTime, endDateTime);

        if (trades.isEmpty()) {
            return ResponseEntity.ok(StockPriceResponseDTO.builder()
                    .message("There are no trades in the given date range")
                    .build());
        }

        BigDecimal highest = trades.stream()
                .map(TradeDTO::getPrice)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        BigDecimal lowest = trades.stream()
                .map(TradeDTO::getPrice)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        return ResponseEntity.ok(StockPriceResponseDTO.builder()
                .symbol(stockSymbol)
                .highest(highest)
                .lowest(lowest)
                .build());
    }
}
