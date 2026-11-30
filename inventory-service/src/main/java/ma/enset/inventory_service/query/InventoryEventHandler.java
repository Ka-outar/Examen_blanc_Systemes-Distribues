package ma.enset.inventory_service.query;

import lombok.AllArgsConstructor;
import ma.enset.inventory_service.commonapi.CategoryCreatedEvent;
import ma.enset.inventory_service.commonapi.ProductCreatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class InventoryEventHandler {

    private CategoryRepository categoryRepository;
    private ProductRepository productRepository;

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        Category category = new Category(
                event.getId(),
                event.getNom(),
                event.getDescription(),
                null
        );
        categoryRepository.save(category);
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        Category category = null;
        if (event.getCategoryId() != null) {
            category = categoryRepository.findById(event.getCategoryId()).orElse(null);
        }
        Product product = new Product(
                event.getId(),
                event.getNom(),
                event.getPrix(),
                event.getQuantite(),
                event.getState(),
                category
        );
        productRepository.save(product);
    }
}