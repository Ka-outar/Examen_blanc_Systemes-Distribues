package ma.enset.inventory_service.commands;

import lombok.AllArgsConstructor;
import ma.enset.inventory_service.commonapi.CreateProductCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/products")
@AllArgsConstructor
public class ProductCommandController {

    private CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createProduct(@RequestBody CreateProductRequestDTO request) {
        return commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                request.getNom(),
                request.getPrix(),
                request.getQuantite(),
                request.getState(),
                request.getCategoryId()
        ));
    }
}