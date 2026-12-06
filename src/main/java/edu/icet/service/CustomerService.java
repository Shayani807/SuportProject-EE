package edu.icet.service;

import edu.icet.dto.CustomerDto;
import java.util.List;

public interface CustomerService {
    CustomerDto saveCustomer(CustomerDto dto);
    List<CustomerDto> getAllCustomers();
    CustomerDto getCustomerById(Long id);
    CustomerDto updateCustomer(CustomerDto dto);
    void deleteCustomer(Long id);
}