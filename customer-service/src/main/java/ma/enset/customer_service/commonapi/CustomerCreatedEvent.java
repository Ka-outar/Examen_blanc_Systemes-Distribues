package ma.enset.customer_service.commonapi;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerCreatedEvent {
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}