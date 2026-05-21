package com.dvtsoftware.stocktrade.service;

import com.dvtsoftware.stocktrade.dto.TradeDTO;
import com.dvtsoftware.stocktrade.exception.ResourceNotFoundException;
import com.dvtsoftware.stocktrade.model.Trade;
import com.dvtsoftware.stocktrade.repository.TradeRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class TradeServiceTest {

    @Mock
    private TradeRepository tradeRepository;

    @InjectMocks
    private TradeService tradeService;

    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetTradesInDateRange_NormalCase() {
        String symbol = "AAPL";
        LocalDateTime start = LocalDateTime.of(2023, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(2023, 1, 31, 23, 59);

        Trade t1 = Trade.builder().id(1).price(new BigDecimal("150.00")).build();
        Trade t2 = Trade.builder().id(2).price(new BigDecimal("160.00")).build();
        Trade t3 = Trade.builder().id(3).price(new BigDecimal("140.00")).build();

        when(tradeRepository.existsBySymbol(symbol)).thenReturn(true);
        when(tradeRepository.findBySymbolAndTimestampBetweenOrderByIdAsc(symbol, start, end))
                .thenReturn(Arrays.asList(t1, t2, t3));

        List<TradeDTO> result = tradeService.getTradesInDateRange(symbol, start, end);

        assertEquals(3, result.size());
        assertEquals(new BigDecimal("150.00"), result.getFirst().getPrice());
        verify(tradeRepository).findBySymbolAndTimestampBetweenOrderByIdAsc(symbol, start, end);
    }

    @Test
    public void testGetTradesInDateRange_NoTradesInRange() {
        String symbol = "AAPL";
        LocalDateTime start = LocalDateTime.of(2023, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(2023, 1, 31, 23, 59);

        when(tradeRepository.existsBySymbol(symbol)).thenReturn(true);
        when(tradeRepository.findBySymbolAndTimestampBetweenOrderByIdAsc(symbol, start, end))
                .thenReturn(Collections.emptyList());

        List<TradeDTO> result = tradeService.getTradesInDateRange(symbol, start, end);

        assertTrue(result.isEmpty());
    }

    @Test(expected = ResourceNotFoundException.class)
    public void testGetTradesInDateRange_StockNotFound() {
        String symbol = "UNKNOWN";
        LocalDateTime start = LocalDateTime.of(2023, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(2023, 1, 31, 23, 59);

        when(tradeRepository.existsBySymbol(symbol)).thenReturn(false);

        tradeService.getTradesInDateRange(symbol, start, end);
    }

    @Test
    public void testStockExists() {
        String symbol = "AAPL";
        when(tradeRepository.existsBySymbol(symbol)).thenReturn(true);
        assertTrue(tradeService.stockExists(symbol));

        when(tradeRepository.existsBySymbol("UNKNOWN")).thenReturn(false);
        assertFalse(tradeService.stockExists("UNKNOWN"));
    }
}
