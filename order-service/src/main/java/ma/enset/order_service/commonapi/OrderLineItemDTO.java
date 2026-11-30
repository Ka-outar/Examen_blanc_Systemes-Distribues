package ma.enset.order_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderLineItemDTO {
    private String productId;
    private int quantite;
    private double prixUnitaire;
    private double remise;
}