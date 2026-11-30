package ma.enset.customer_service.commands;

import lombok.Data;

@Data
public class CreateCustomerRequestDTO {
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}