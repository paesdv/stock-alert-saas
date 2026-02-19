package saas.actionalert.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import saas.actionalert.domain.StockAlert;
import saas.actionalert.domain.User;

import java.util.List;

public interface StockAlertRepository extends JpaRepository<StockAlert, Long> {
    List<StockAlert> findByIsActiveTrue();

    List<StockAlert> findByUser(User user);
}
