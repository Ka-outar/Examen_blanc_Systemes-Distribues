package ma.enset.order_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
public class CreateOrderCommand {
    @TargetAggregateIdentifier
    private String id;
    private Date dateCommande;
    private Date dateLivraison;
    private String adresseLivraison;
    private OrderStatus statut;
    private String customerId;
    private List<OrderLineItemDTO> orderLines;
}