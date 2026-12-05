package pl.vistula.firstjavacrudrest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.net.URI;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public List<Customer> getAllCustomers(@RequestParam(name = "name", required = false) String name) {
        if (name == null || name.isBlank()) {
            return customerRepository.findAll();
        }

        String search = name.strip();
        return customerRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(search, search);
    }

    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        return Map.of(
                "totalCustomers", customerRepository.count(),
                "contributorStudentId", "71485"
        );
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable("id") Long id) {
        return findCustomer(id);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(
            @PathVariable("id") Long id,
            @Valid @RequestBody CustomerRequest request
    ) {
        Customer customer = findCustomer(id);
        customer.updateDetails(request.firstName(), request.lastName(), request.email());
        return customerRepository.save(customer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable("id") Long id) {
        customerRepository.delete(findCustomer(id));
        return ResponseEntity.noContent().build();
    }

    private Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer " + id + " was not found"
                ));
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody CustomerRequest request) {
        Customer customer = new Customer(request.firstName(), request.lastName(), request.email());
        Customer saved = customerRepository.save(customer);

        return ResponseEntity.created(URI.create("/api/customers/" + saved.getId()))
                .body(saved);
    }

    public record CustomerRequest(
            @NotBlank String firstName,
            @NotBlank String lastName,
            @NotBlank @Email String email
    ) {
    }
}
