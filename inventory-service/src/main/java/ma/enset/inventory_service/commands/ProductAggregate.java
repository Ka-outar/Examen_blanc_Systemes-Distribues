package ma.enset.inventory_service.commands;

import ma.enset.inventory_service.commonapi.CreateProductCommand;
import ma.enset.inventory_service.commonapi.ProductCreatedEvent;
import ma.enset.inventory_service.commonapi.ProductState;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class ProductAggregate {
    @AggregateIdentifier
    private String id;
    private String nom;
    private double prix;
    private int quantite;
    private ProductState state;
    private String categoryId;

    public ProductAggregate() {
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        if (command.getPrix() < 0) {
            throw new RuntimeException("Le prix ne peut pas être négatif !");
        }
        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrix(),
                command.getQuantite(),
                command.getState(),
                command.getCategoryId()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.id = event.getId();
        this.nom = event.getNom();
        this.prix = event.getPrix();
        this.quantite = event.getQuantite();
        this.state = event.getState();
        this.categoryId = event.getCategoryId();
    }
}