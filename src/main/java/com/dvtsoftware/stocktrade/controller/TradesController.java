package com.dvtsoftware.stocktrade.controller;

import com.dvtsoftware.stocktrade.dto.TradeDTO;
import com.dvtsoftware.stocktrade.service.TradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/trades")
@RequiredArgsConstructor
public class TradesController {

    private final TradeService tradeService;

    @PostMapping
    public ResponseEntity<TradeDTO> createTrade(@Valid @RequestBody TradeDTO tradeDTO) {
        TradeDTO savedTrade = tradeService.saveTrade(tradeDTO);
        return new ResponseEntity<>(savedTrade, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TradeDTO> getTradeById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(tradeService.getTradeById(id));
    }

    @GetMapping
    public ResponseEntity<List<TradeDTO>> getAllTrades() {
        return ResponseEntity.ok(tradeService.getAllTrades());
    }

    @GetMapping("/users/{userID}")
    public ResponseEntity<List<TradeDTO>> getTradesByUserId(@PathVariable("userID") Integer userID) {
        return ResponseEntity.ok(tradeService.getTradesByUserId(userID));
    }

    @GetMapping("/stocks/{stockSymbol}")
    public ResponseEntity<List<TradeDTO>> getTradesByStock(
            @PathVariable("stockSymbol") String stockSymbol,
            @RequestParam("type") String type,
            @RequestParam("start") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate start,
            @RequestParam("end") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {

        LocalDateTime startDateTime = start.atStartOfDay();
        LocalDateTime endDateTime = end.atTime(LocalTime.MAX);

        List<TradeDTO> trades = tradeService.getTradesByStock(stockSymbol, type, startDateTime, endDateTime);
        return ResponseEntity.ok(trades);
    }
}
