package ma.enset.inventory_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@AllArgsConstructor
public class CreateCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String description;
}