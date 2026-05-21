package com.dvtsoftware.stocktrade.repository;

import com.dvtsoftware.stocktrade.model.Trade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TradeRepository extends JpaRepository<Trade, Integer> {
    List<Trade> findAllByOrderByIdAsc();
    List<Trade> findByUserIdOrderByIdAsc(Integer userId);
    List<Trade> findBySymbolAndTypeAndTimestampBetweenOrderByIdAsc(String symbol, String type, LocalDateTime start, LocalDateTime end);
    List<Trade> findBySymbolAndTimestampBetweenOrderByIdAsc(String symbol, LocalDateTime start, LocalDateTime end);
    boolean existsBySymbol(String symbol);
}
