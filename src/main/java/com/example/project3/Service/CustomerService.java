package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.CustomerDTOIn;
import com.example.project3.DTO.CustomerDTOOut;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Repository.CustomerRepository;
import com.example.project3.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    // 1. Register Customer (assign user as customer)
    public void register(CustomerDTOIn dto) {
        User user = userRepository.findUserById(dto.getUserId());

        if (user == null) {
            throw new ApiException("User not found");
        }

        if (!user.getRole().equals("CUSTOMER")) {
            throw new ApiException("User must have CUSTOMER role");
        }

        if (user.getCustomer() != null) {
            throw new ApiException("This user is already registered as Customer");
        }



        Customer customer = new Customer();
        customer.setUser(user);
        customer.setPhoneNumber(dto.getPhoneNumber());

        customerRepository.save(customer);

        user.setCustomer(customer);
        userRepository.save(user);
    }

    // 2. Get all customers
    public List<CustomerDTOOut> getAll() {
        return customerRepository.findAll().stream()
                .map(c -> new CustomerDTOOut(
                        c.getId(),
                        c.getUser().getUsername(),
                        c.getUser().getEmail()
                ))
                .collect(Collectors.toList());
    }

    // 3. Get customer by id
    public CustomerDTOOut getById(Integer id) {
        Customer customer = customerRepository.findCustomerById(id);

        if (customer == null) {
            throw new ApiException("Customer not found");
        }

        return new CustomerDTOOut(
                customer.getId(),
                customer.getUser().getUsername(),
                customer.getUser().getEmail()
        );
    }

    // 4. Delete customer
    public void delete(Integer id) {
        Customer customer = customerRepository.findCustomerById(id);

        if (customer == null) {
            throw new ApiException("Customer not found");
        }

        customerRepository.delete(customer);
    }
}
