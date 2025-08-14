package com.example.customerservice;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    /**
     * @Creat on hashmap
     * */
    private Map<Long, Customer> customers = new HashMap<>();

    @Operation(summary = "Create a new customer", description = "Adds a new customer to the system")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Customer created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid customer data")
    })
    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        customers.put(customer.getId(), customer);
        return customer;
    }

    @Operation(summary = "Get a customer by ID", description = "Retrieves a customer by their ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Customer found"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable Long id) {
        return customers.get(id);
    }


    /**
     * @Create on DB
     * */
    @Autowired
    private CustomerRepository customerRepository;

    @Operation(summary = "Create a new customer", description = "Adds a new customer to the database")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Customer created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid customer data")
    })
    @PostMapping("/on-db")
    public ResponseEntity<CustomerDB> createCustomerOnDB(@RequestBody CustomerDB customer) {
        return ResponseEntity.ok(customerRepository.save(customer));
    }

    @Operation(summary = "Get a customer by ID", description = "Retrieves a customer by their ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Customer found"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @GetMapping("/on-db/{id}")
    public ResponseEntity<CustomerDB> getCustomerFromDB(@PathVariable Long id) {
        return customerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}