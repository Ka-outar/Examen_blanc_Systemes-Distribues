package ma.enset.inventory_service.commands;

import lombok.Data;
import ma.enset.inventory_service.commonapi.ProductState;

@Data
public class CreateProductRequestDTO {
    private String nom;
    private double prix;
    private int quantite;
    private ProductState state;
    private String categoryId;
}