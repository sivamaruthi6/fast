package com.mytech.customer.service;

import com.mytech.customer.dto.CustomerDTO;
import com.mytech.customer.entity.Customer;
import com.mytech.customer.exception.DuplicateResourceException;
import com.mytech.customer.exception.ResourceNotFoundException;
import com.mytech.customer.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    private CustomerDTO customerDTO;
    private Customer customer;

    @BeforeEach
    void setUp() {
        customerDTO = new CustomerDTO();
        customerDTO.setId(1L);
        customerDTO.setFirstName("John");
        customerDTO.setLastName("Doe");
        customerDTO.setAge(30);
        customerDTO.setGender("male");
        customerDTO.setMobileNumber("9876543210");
        customerDTO.setEmail("john@example.com");

        customer = new Customer();
        customer.setId(1L);
        customer.setFirstName("John");
        customer.setLastName("Doe");
        customer.setAge(30);
        customer.setGender("male");
        customer.setMobileNumber("9876543210");
        customer.setEmail("john@example.com");
    }

    @Test
    void testCreateCustomer_Success() {
        when(customerRepository.existsByEmail(anyString())).thenReturn(false);
        when(customerRepository.existsByMobileNumber(anyString())).thenReturn(false);
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);

        CustomerDTO result = customerService.createCustomer(customerDTO);

        assertNotNull(result);
        assertEquals("John", result.getFirstName());
        assertEquals("john@example.com", result.getEmail());
        verify(customerRepository, times(1)).save(any(Customer.class));
    }

    @Test
    void testCreateCustomer_DuplicateEmail() {
        when(customerRepository.existsByEmail(customerDTO.getEmail())).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> {
            customerService.createCustomer(customerDTO);
        });

        verify(customerRepository, never()).save(any(Customer.class));
    }

    @Test
    void testCreateCustomer_DuplicateMobileNumber() {
        when(customerRepository.existsByEmail(customerDTO.getEmail())).thenReturn(false);
        when(customerRepository.existsByMobileNumber(customerDTO.getMobileNumber())).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> {
            customerService.createCustomer(customerDTO);
        });

        verify(customerRepository, never()).save(any(Customer.class));
    }

    @Test
    void testGetCustomerById_Success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        CustomerDTO result = customerService.getCustomerById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("John", result.getFirstName());
    }

    @Test
    void testGetCustomerById_NotFound() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            customerService.getCustomerById(1L);
        });
    }

    @Test
    void testGetAllCustomers_Success() {
        List<Customer> customers = new ArrayList<>();
        customers.add(customer);

        Customer customer2 = new Customer();
        customer2.setId(2L);
        customer2.setFirstName("Jane");
        customer2.setLastName("Smith");
        customer2.setAge(28);
        customer2.setGender("female");
        customer2.setMobileNumber("9876543211");
        customer2.setEmail("jane@example.com");
        customers.add(customer2);

        when(customerRepository.findAll()).thenReturn(customers);

        List<CustomerDTO> result = customerService.getAllCustomers();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getFirstName());
        assertEquals("Jane", result.get(1).getFirstName());
    }

    @Test
    void testGetAllCustomers_Empty() {
        when(customerRepository.findAll()).thenReturn(new ArrayList<>());

        List<CustomerDTO> result = customerService.getAllCustomers();

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    void testUpdateCustomer_Success() {
        CustomerDTO updateDTO = new CustomerDTO();
        updateDTO.setFirstName("Jonathan");
        updateDTO.setLastName("Doe");
        updateDTO.setAge(31);
        updateDTO.setGender("male");
        updateDTO.setMobileNumber("9876543210");
        updateDTO.setEmail("john@example.com");

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(customerRepository.existsByEmail("john@example.com")).thenReturn(false);
        when(customerRepository.existsByMobileNumber("9876543210")).thenReturn(false);
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);

        CustomerDTO result = customerService.updateCustomer(1L, updateDTO);

        assertNotNull(result);
        verify(customerRepository, times(1)).save(any(Customer.class));
    }

    @Test
    void testUpdateCustomer_NotFound() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            customerService.updateCustomer(1L, customerDTO);
        });
    }

    @Test
    void testUpdateCustomer_DuplicateEmail() {
        CustomerDTO updateDTO = new CustomerDTO();
        updateDTO.setFirstName("Jonathan");
        updateDTO.setLastName("Doe");
        updateDTO.setAge(31);
        updateDTO.setGender("male");
        updateDTO.setMobileNumber("9876543210");
        updateDTO.setEmail("differentemail@example.com");

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(customerRepository.existsByEmail("differentemail@example.com")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> {
            customerService.updateCustomer(1L, updateDTO);
        });
    }

    @Test
    void testDeleteCustomer_Success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        doNothing().when(customerRepository).delete(customer);

        assertDoesNotThrow(() -> customerService.deleteCustomer(1L));
        verify(customerRepository, times(1)).delete(customer);
    }

    @Test
    void testDeleteCustomer_NotFound() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            customerService.deleteCustomer(1L);
        });
    }
}
