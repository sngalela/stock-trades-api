package com.dvtsoftware.stocktrade.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class DuplicateTradeIdException extends RuntimeException {
    public DuplicateTradeIdException(String message) {
        super(message);
    }
}
