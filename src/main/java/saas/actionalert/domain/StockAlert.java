package saas.actionalert.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "stock_alerts")
public class StockAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String symbol;

    private BigDecimal targetPrice;

    // Adicione esta linha abaixo para mudar o nome da coluna no MySQL
    @Column(name = "alert_condition")
    @Enumerated(EnumType.STRING)
    private AlertCondition condition;

    private boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}