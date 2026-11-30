package ma.enset.inventory_service.commands;

import lombok.AllArgsConstructor;
import ma.enset.inventory_service.commonapi.CreateCategoryCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/categories")
@AllArgsConstructor
public class CategoryCommandController {

    private CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createCategory(@RequestBody CreateCategoryRequestDTO request) {
        return commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                request.getNom(),
                request.getDescription()
        ));
    }
}