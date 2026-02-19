package saas.actionalert.dto;

import saas.actionalert.domain.AlertCondition;
import java.math.BigDecimal;

public record CreateAlertRequest (String symbol, BigDecimal targetPrice, AlertCondition condition) {
}
