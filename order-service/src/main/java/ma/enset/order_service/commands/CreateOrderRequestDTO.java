package ma.enset.order_service.commands;

import lombok.Data;
import ma.enset.order_service.commonapi.OrderLineItemDTO;

import java.util.Date;
import java.util.List;

@Data
public class CreateOrderRequestDTO {
    private Date dateLivraison;
    private String adresseLivraison;
    private String customerId;
    private List<OrderLineItemDTO> orderLines;
}