package lk.ijse.backend.service.impl;

import lk.ijse.backend.dto.CustomerDto;
import lk.ijse.backend.entity.Customer;
import lk.ijse.backend.repo.CustomerRepo;
import lk.ijse.backend.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private  final ModelMapper modelMapper;

    @Override
    public void saveCustomer(CustomerDto dto) {
        customerRepo.save(modelMapper.map(dto, Customer.class));
    }

    @Override
    public List<CustomerDto> getAllCustomers() {
        return customerRepo.findAll().stream()
                .map(c -> modelMapper.map(c, CustomerDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public CustomerDto getCustomerById(String id) {
        Optional<Customer> opt = customerRepo.findById(id);
        return opt.map(c -> modelMapper.map(c, CustomerDto.class)).orElse(null);
    }

    @Override
    public CustomerDto createCustomer(CustomerDto dto) {
        Customer saved = customerRepo.save(modelMapper.map(dto, Customer.class));
        return modelMapper.map(saved, CustomerDto.class);
    }

    @Override
    public CustomerDto updateCustomer(CustomerDto dto) {
        customerRepo.save(modelMapper.map(dto, Customer.class));
        return dto;
    }

    @Override
    public void deleteCustomer(String id) {
        customerRepo.deleteById(id);
    }
}