package ma.enset.order_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderStatusUpdatedEvent {
    private String id;
    private OrderStatus statut;
}