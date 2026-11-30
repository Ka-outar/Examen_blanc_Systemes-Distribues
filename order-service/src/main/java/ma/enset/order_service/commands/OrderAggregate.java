package ma.enset.order_service.commands;

import ma.enset.order_service.commonapi.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;
import java.util.List;

@Aggregate
public class OrderAggregate {
    @AggregateIdentifier
    private String id;
    private Date dateCommande;
    private Date dateLivraison;
    private String adresseLivraison;
    private OrderStatus statut;
    private String customerId;
    private List<OrderLineItemDTO> orderLines;

    public OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        if (command.getOrderLines() == null || command.getOrderLines().isEmpty()) {
            throw new RuntimeException("Une commande doit contenir au moins une ligne de commande !");
        }
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getDateCommande(),
                command.getDateLivraison(),
                command.getAdresseLivraison(),
                command.getStatut(),
                command.getCustomerId(),
                command.getOrderLines()
        ));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.id = event.getId();
        this.dateCommande = event.getDateCommande();
        this.dateLivraison = event.getDateLivraison();
        this.adresseLivraison = event.getAdresseLivraison();
        this.statut = event.getStatut();
        this.customerId = event.getCustomerId();
        this.orderLines = event.getOrderLines();
    }

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {
        AggregateLifecycle.apply(new OrderStatusUpdatedEvent(
                command.getId(),
                command.getStatut()
        ));
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {
        this.statut = event.getStatut();
    }
}