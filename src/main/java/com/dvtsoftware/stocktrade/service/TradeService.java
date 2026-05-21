package com.dvtsoftware.stocktrade.service;

import com.dvtsoftware.stocktrade.dto.TradeDTO;
import com.dvtsoftware.stocktrade.exception.DuplicateTradeIdException;
import com.dvtsoftware.stocktrade.exception.ResourceNotFoundException;
import com.dvtsoftware.stocktrade.mapper.TradeMapper;
import com.dvtsoftware.stocktrade.model.Trade;
import com.dvtsoftware.stocktrade.repository.TradeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TradeService {

    private final TradeRepository tradeRepository;

    @Transactional
    public void eraseAll() {
        tradeRepository.deleteAll();
    }

    @Transactional
    public TradeDTO saveTrade(TradeDTO tradeDTO) {
        if (tradeRepository.existsById(tradeDTO.getId())) {
            throw new DuplicateTradeIdException("Trade with ID " + tradeDTO.getId() + " already exists");
        }
        Trade trade = TradeMapper.toEntity(tradeDTO);
        Trade savedTrade = tradeRepository.save(trade);
        return TradeMapper.toDTO(savedTrade);
    }

    public TradeDTO getTradeById(Integer id) {
        Trade trade = tradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trade not found"));
        return TradeMapper.toDTO(trade);
    }

    public List<TradeDTO> getAllTrades() {
        return tradeRepository.findAllByOrderByIdAsc().stream()
                .map(TradeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TradeDTO> getTradesByUserId(Integer userId) {
        List<Trade> trades = tradeRepository.findByUserIdOrderByIdAsc(userId);
        if (trades.isEmpty()) {
            throw new ResourceNotFoundException("No trades found for user ID " + userId);
        }
        return trades.stream()
                .map(TradeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TradeDTO> getTradesByStock(String symbol, String type, LocalDateTime start, LocalDateTime end) {
        if (!tradeRepository.existsBySymbol(symbol)) {
            throw new ResourceNotFoundException("Stock symbol not found");
        }
        return tradeRepository.findBySymbolAndTypeAndTimestampBetweenOrderByIdAsc(symbol, type, start, end).stream()
                .map(TradeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TradeDTO> getTradesInDateRange(String symbol, LocalDateTime start, LocalDateTime end) {
        if (!tradeRepository.existsBySymbol(symbol)) {
            throw new ResourceNotFoundException("Stock symbol not found");
        }
        return tradeRepository.findBySymbolAndTimestampBetweenOrderByIdAsc(symbol, start, end).stream()
                .map(TradeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public boolean stockExists(String symbol) {
        return tradeRepository.existsBySymbol(symbol);
    }
}
