package com.dvtsoftware.stocktrade.mapper;

import com.dvtsoftware.stocktrade.dto.TradeDTO;
import com.dvtsoftware.stocktrade.dto.UserDTO;
import com.dvtsoftware.stocktrade.model.Trade;
import com.dvtsoftware.stocktrade.model.User;

public class TradeMapper {

    public static TradeDTO toDTO(Trade trade) {
        if (trade == null) return null;
        return TradeDTO.builder()
                .id(trade.getId())
                .type(trade.getType())
                .user(toUserDTO(trade.getUser()))
                .symbol(trade.getSymbol())
                .shares(trade.getShares())
                .price(trade.getPrice())
                .timestamp(trade.getTimestamp())
                .build();
    }

    public static Trade toEntity(TradeDTO tradeDTO) {
        if (tradeDTO == null) return null;
        return Trade.builder()
                .id(tradeDTO.getId())
                .type(tradeDTO.getType())
                .user(toUserEntity(tradeDTO.getUser()))
                .symbol(tradeDTO.getSymbol())
                .shares(tradeDTO.getShares())
                .price(tradeDTO.getPrice())
                .timestamp(tradeDTO.getTimestamp())
                .build();
    }

    public static UserDTO toUserDTO(User user) {
        if (user == null) return null;
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .build();
    }

    public static User toUserEntity(UserDTO userDTO) {
        if (userDTO == null) return null;
        return new User(userDTO.getId(), userDTO.getName());
    }
}
