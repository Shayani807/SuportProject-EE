package edu.icet.controller;

import edu.icet.dto.CustomerDto;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
@CrossOrigin
@Slf4j
public class CustomerController {

    private final CustomerService service;

    // CREATE - C
    @PostMapping("/save")
    public CustomerDto save(@RequestBody CustomerDto dto) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        log.info("SAVE | TIME: {} | DETAILS: {}", time, dto);
        return service.saveCustomer(dto);
    }

    // READ - R (All)
    @GetMapping("/get-all")
    public List<CustomerDto> getAll() {
        return service.getAllCustomers();
    }

    // READ - R (By Id)
    @GetMapping("/get-by-id/{id}")
    public CustomerDto getById(@PathVariable Long id) {
        return service.getCustomerById(id);
    }

    // UPDATE - U
    @PutMapping("/update")
    public CustomerDto update(@RequestBody CustomerDto dto) {
        return service.updateCustomer(dto);
    }

    // DELETE - D
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteCustomer(id);
    }
}