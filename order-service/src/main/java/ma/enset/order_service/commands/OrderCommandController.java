package ma.enset.order_service.commands;

import lombok.AllArgsConstructor;
import ma.enset.order_service.commonapi.CreateOrderCommand;
import ma.enset.order_service.commonapi.OrderStatus;
import ma.enset.order_service.commonapi.UpdateOrderStatusCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
@AllArgsConstructor
public class OrderCommandController {

    private CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderRequestDTO request) {
        return commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                new Date(),
                request.getDateLivraison(),
                request.getAdresseLivraison(),
                OrderStatus.CREATED,
                request.getCustomerId(),
                request.getOrderLines()
        ));
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateOrderStatusRequestDTO request) {
        return commandGateway.send(new UpdateOrderStatusCommand(
                request.getOrderId(),
                request.getStatut()
        ));
    }
}