package lk.ijse.backend.service;

import lk.ijse.backend.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    void saveCustomer(CustomerDto dto);

    List<CustomerDto> getAllCustomers();

    CustomerDto getCustomerById(String id);

    CustomerDto createCustomer(CustomerDto dto);

    CustomerDto updateCustomer(CustomerDto dto);

    void deleteCustomer(String id);
}
