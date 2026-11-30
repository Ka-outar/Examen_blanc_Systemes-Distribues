package ma.enset.inventory_service.commands;

import lombok.Data;

@Data
public class CreateCategoryRequestDTO {
    private String nom;
    private String description;
}