package saas.actionalert.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import saas.actionalert.domain.AlertCondition;
import saas.actionalert.domain.StockAlert;
import saas.actionalert.domain.User;
import saas.actionalert.repository.StockAlertRepository;
import saas.actionalert.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StockAlertService {

    private final StockAlertRepository stockAlertRepository;
    private final UserRepository userRepository;

    public StockAlert createAlert(Long userId, String symbol, BigDecimal targetPrice, AlertCondition condition){

        User user = userRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("Utilizador não encontrado."));

        StockAlert alert = new StockAlert();
        alert.setSymbol(symbol);
        alert.setTargetPrice(targetPrice);
        alert.setCondition(condition);
        alert.setUser(user);


        return stockAlertRepository.save(alert);

    }

    public void disableAlert(Long alertId) {
        StockAlert alert = stockAlertRepository.findById(alertId)
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado"));

        alert.setActive(false);
        stockAlertRepository.save(alert);
    }

    public List<StockAlert> getAllActiveAlerts(){
        return stockAlertRepository.findByIsActiveTrue();
    }

}
