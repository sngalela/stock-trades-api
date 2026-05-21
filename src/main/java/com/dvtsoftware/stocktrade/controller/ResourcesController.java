package com.dvtsoftware.stocktrade.controller;

import com.dvtsoftware.stocktrade.service.TradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/erase")
@RequiredArgsConstructor
public class ResourcesController {

    private final TradeService tradeService;

    @DeleteMapping
    public ResponseEntity<Void> eraseAll() {
        tradeService.eraseAll();
        return ResponseEntity.ok().build();
    }
}
