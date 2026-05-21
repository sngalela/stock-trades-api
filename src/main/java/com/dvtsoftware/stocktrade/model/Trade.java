package com.dvtsoftware.stocktrade.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "trades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trade {
    @Id
    @NotNull(message = "Trade ID is required")
    private Integer id;

    @Column(nullable = false)
    @Pattern(regexp = "buy|sell", message = "Type must be either 'buy' or 'sell'")
    private String type;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "user_id", nullable = false)
    @NotNull(message = "User is required")
    private User user;

    @Column(nullable = false)
    @NotBlank(message = "Symbol is required")
    private String symbol;

    @Column(nullable = false)
    @NotNull(message = "Shares are required")
    @Min(1)
    @Max(100)
    private Integer shares;

    @Column(nullable = false)
    @NotNull(message = "Price is required")
    @DecimalMin("0.01")
    private BigDecimal price;

    @Column(nullable = false)
    @NotNull(message = "Timestamp is required")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
}
