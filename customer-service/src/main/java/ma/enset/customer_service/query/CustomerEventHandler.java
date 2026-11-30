package ma.enset.customer_service.query;

import lombok.AllArgsConstructor;
import ma.enset.customer_service.commonapi.CustomerCreatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerEventHandler {

    private CustomerRepository customerRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        Customer customer = new Customer(
                event.getId(),
                event.getNom(),
                event.getAdresse(),
                event.getEmail(),
                event.getTelephone()
        );
        customerRepository.save(customer);
    }
}