package ma.enset.order_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
public class UpdateOrderStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private OrderStatus statut;
}