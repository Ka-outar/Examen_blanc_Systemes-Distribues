package ma.enset.order_service.commands;

import lombok.Data;
import ma.enset.order_service.commonapi.OrderStatus;

@Data
public class UpdateOrderStatusRequestDTO {
    private String orderId;
    private OrderStatus statut;
}