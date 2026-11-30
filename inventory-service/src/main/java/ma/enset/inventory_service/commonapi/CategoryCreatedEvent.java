package ma.enset.inventory_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryCreatedEvent {
    private String id;
    private String nom;
    private String description;
}