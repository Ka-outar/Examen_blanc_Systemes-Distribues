package ma.enset.inventory_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
public class CreateProductCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private double prix;
    private int quantite;
    private ProductState state;
    private String categoryId;
}