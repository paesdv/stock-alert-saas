package saas.actionalert.client.dto;

import java.math.BigDecimal;

public record StockDto(String symbol, BigDecimal regularMarketPrice) {
}
