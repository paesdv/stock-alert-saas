package saas.actionalert.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import saas.actionalert.client.StockClient;
import saas.actionalert.domain.StockAlert;
import saas.actionalert.service.StockAlertService;
import saas.actionalert.service.WhatsAppService;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class StackMonitor {

    private final StockAlertService stockAlertService;
    private final StockClient stockClient;
    private final WhatsAppService whatsAppService;

    @Scheduled(fixedRate = 60000) // Roda a cada 1 minuto
    public void checkPrices() {
        List<StockAlert> activeAlerts = stockAlertService.getAllActiveAlerts();

        if (activeAlerts.isEmpty()) return;

        for (StockAlert alert : activeAlerts) {
            BigDecimal currentPrice = stockClient.getPrice(alert.getSymbol());
            if (currentPrice == null) continue;

            boolean shouldNotify = false;

            if (alert.getCondition().name().equals("ABOVE") &&
                    currentPrice.compareTo(alert.getTargetPrice()) >= 0) {
                shouldNotify = true;
            } else if (alert.getCondition().name().equals("BELOW") &&
                    currentPrice.compareTo(alert.getTargetPrice()) <= 0) {
                shouldNotify = true;
            }

            if (shouldNotify) {
                // Tenta usar o número do usuário, senão usa o seu de teste
                String destino = (alert.getUser().getPhoneNumber() != null)
                        ? alert.getUser().getPhoneNumber()
                        : "+5515996174608";

                whatsAppService.enviarNotificacao(destino, alert.getSymbol(), currentPrice.toString());

                // Desativa o alerta no banco de dados imediatamente
                stockAlertService.disableAlert(alert.getId());
            }
        }
    }
}