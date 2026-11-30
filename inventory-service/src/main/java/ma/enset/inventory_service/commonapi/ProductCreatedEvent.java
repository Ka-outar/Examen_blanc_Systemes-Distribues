package ma.enset.inventory_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductCreatedEvent {
    private String id;
    private String nom;
    private double prix;
    private int quantite;
    private ProductState state;
    private String categoryId;
}