package com.example.__midterm_webtech.controller;

import com.example.__midterm_webtech.model.Customer;
import com.example.__midterm_webtech.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> saveCustomer(@RequestBody Customer customer, @RequestParam Long villageId) {
        return new ResponseEntity<>(customerService.saveCustomer(customer, villageId), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<Customer>> getCustomersWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(customerService.getCustomersWithPagination(page, size));
    }

    @GetMapping("/sorted/name")
    public ResponseEntity<List<Customer>> getCustomersSortedByName(
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(customerService.getCustomersSortedByName(direction));
    }

    @GetMapping("/paged")
    public ResponseEntity<Page<Customer>> getCustomersWithPaginationAndSorting(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(customerService.getCustomersWithPaginationAndSorting(page, size, sortBy, direction));
    }

    @GetMapping("/province/name/{provinceName}")
    public ResponseEntity<List<Customer>> getCustomersByProvinceName(@PathVariable String provinceName) {
        return ResponseEntity.ok(customerService.getCustomersByProvinceName(provinceName));
    }

    @GetMapping("/province/code/{provinceCode}")
    public ResponseEntity<List<Customer>> getCustomersByProvinceCode(@PathVariable String provinceCode) {
        return ResponseEntity.ok(customerService.getCustomersByProvinceCode(provinceCode));
    }
}
