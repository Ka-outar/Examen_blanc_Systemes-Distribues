package ma.enset.customer_service.commands;

import ma.enset.customer_service.commonapi.CreateCustomerCommand;
import ma.enset.customer_service.commonapi.CustomerCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class CustomerAggregate {
    @AggregateIdentifier
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;

    public CustomerAggregate() {
        // Constructeur vide obligatoire pour Axon
    }

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        // Validation simple (optionnel)
        if (command.getNom() == null || command.getNom().isEmpty()) {
            throw new RuntimeException("Le nom du client est obligatoire !");
        }
        // Publier l'événement vers Axon Server
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getAdresse(),
                command.getEmail(),
                command.getTelephone()
        ));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        // Mettre à jour l'état de l'agrégat
        this.id = event.getId();
        this.nom = event.getNom();
        this.adresse = event.getAdresse();
        this.email = event.getEmail();
        this.telephone = event.getTelephone();
    }
}