package ma.enset.inventory_service.query;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.inventory_service.commonapi.ProductState;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    private String id;
    private String nom;
    private double prix;
    private int quantite;

    @Enumerated(EnumType.STRING)
    private ProductState state;

    @ManyToOne
    private Category category;
}