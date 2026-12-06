package edu.icet.service;

import edu.icet.dto.CustomerDto;
import edu.icet.entity.Customer;
import edu.icet.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final ModelMapper mapper; // <-- Now this comes from your Config class!

    @Override
    public CustomerDto saveCustomer(CustomerDto dto) {
        Customer saved = repository.save(mapper.map(dto, Customer.class));
        return mapper.map(saved, CustomerDto.class);
    }

    @Override
    public List<CustomerDto> getAllCustomers() {
        return repository.findAll().stream()
                .map(c -> mapper.map(c, CustomerDto.class))
                .toList();
    }

    @Override
    public CustomerDto getCustomerById(Long id) {
        Customer customer = repository.findById(id).orElse(null);
        if (customer == null) return null;
        return mapper.map(customer, CustomerDto.class);
    }

    @Override
    public CustomerDto updateCustomer(CustomerDto dto) {
        Customer updated = repository.save(mapper.map(dto, Customer.class));
        return mapper.map(updated, CustomerDto.class);
    }

    @Override
    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
}