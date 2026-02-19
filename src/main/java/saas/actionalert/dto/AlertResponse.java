package saas.actionalert.dto;

import saas.actionalert.domain.AlertCondition;
import saas.actionalert.domain.StockAlert;

import java.math.BigDecimal;

public record AlertResponse(Long id, String symbol, BigDecimal targetPrice, AlertCondition condition, boolean isActive) {
    public AlertResponse(StockAlert entity){
        this(
                entity.getId(),
                entity.getSymbol(),
                entity.getTargetPrice(),
                entity.getCondition(),
                entity.isActive()
        );
    }
}
