package ma.enset.order_service.query;

import lombok.AllArgsConstructor;
import ma.enset.order_service.commonapi.OrderCreatedEvent;
import ma.enset.order_service.commonapi.OrderLineItemDTO;
import ma.enset.order_service.commonapi.OrderStatusUpdatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class OrderEventHandler {

    private OrderRepository orderRepository;

    @EventHandler
    public void on(OrderCreatedEvent event) {
        Order order = new Order();
        order.setId(event.getId());
        order.setDateCommande(event.getDateCommande());
        order.setDateLivraison(event.getDateLivraison());
        order.setAdresseLivraison(event.getAdresseLivraison());
        order.setStatut(event.getStatut());
        order.setCustomerId(event.getCustomerId());

        List<OrderLine> lines = new ArrayList<>();
        if (event.getOrderLines() != null) {
            for (OrderLineItemDTO dto : event.getOrderLines()) {
                OrderLine line = new OrderLine(
                        UUID.randomUUID().toString(),
                        dto.getProductId(),
                        dto.getQuantite(),
                        dto.getPrixUnitaire(),
                        dto.getRemise(),
                        order
                );
                lines.add(line);
            }
        }
        order.setOrderLines(lines);
        orderRepository.save(order);
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {
        Order order = orderRepository.findById(event.getId()).orElse(null);
        if (order != null) {
            order.setStatut(event.getStatut());
            orderRepository.save(order);
        }
    }
}