package com.dvtsoftware.stocktrade.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradeDTO {
    @NotNull(message = "Trade ID is required")
    private Integer id;

    @Pattern(regexp = "buy|sell", message = "Type must be either 'buy' or 'sell'")
    private String type;

    @Valid
    @NotNull(message = "User is required")
    private UserDTO user;

    @NotBlank(message = "Symbol is required")
    @Size(max = 10, message = "Symbol must be at most 10 characters")
    private String symbol;

    @NotNull(message = "Shares are required")
    @Min(value = 1, message = "Shares must be at least 1")
    @Max(value = 100, message = "Shares must be at most 100")
    private Integer shares;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be at least 0.01")
    private BigDecimal price;

    @NotNull(message = "Timestamp is required")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
}
