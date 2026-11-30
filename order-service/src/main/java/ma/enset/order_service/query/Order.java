package ma.enset.order_service.query;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.order_service.commonapi.OrderStatus;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    private String id;
    private Date dateCommande;
    private Date dateLivraison;
    private String adresseLivraison;

    @Enumerated(EnumType.STRING)
    private OrderStatus statut;

    private String customerId;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderLine> orderLines;
}