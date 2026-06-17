package com.mytech.customer.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mytech.customer.dto.CustomerDTO;
import com.mytech.customer.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @Autowired
    private ObjectMapper objectMapper;

    private CustomerDTO customerDTO;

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
    }

    @Test
    void testCreateCustomer_Success() throws Exception {
        when(customerService.createCustomer(any(CustomerDTO.class))).thenReturn(customerDTO);

        mockMvc.perform(post("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customerDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.email").value("john@example.com"));

        verify(customerService, times(1)).createCustomer(any(CustomerDTO.class));
    }

    @Test
    void testCreateCustomer_InvalidInput() throws Exception {
        CustomerDTO invalidDTO = new CustomerDTO();
        invalidDTO.setFirstName(""); // Invalid: empty
        invalidDTO.setLastName("Doe");
        invalidDTO.setAge(30);
        invalidDTO.setGender("male");
        invalidDTO.setMobileNumber("123"); // Invalid: not 10 digits
        invalidDTO.setEmail("invalid-email"); // Invalid email

        mockMvc.perform(post("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testGetCustomer_Success() throws Exception {
        when(customerService.getCustomerById(1L)).thenReturn(customerDTO);

        mockMvc.perform(get("/api/v1/customers/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"));

        verify(customerService, times(1)).getCustomerById(1L);
    }

    @Test
    void testGetAllCustomers_Success() throws Exception {
        List<CustomerDTO> customers = new ArrayList<>();
        customers.add(customerDTO);

        CustomerDTO customer2 = new CustomerDTO();
        customer2.setId(2L);
        customer2.setFirstName("Jane");
        customer2.setLastName("Smith");
        customer2.setAge(28);
        customer2.setGender("female");
        customer2.setMobileNumber("9876543211");
        customer2.setEmail("jane@example.com");
        customers.add(customer2);

        when(customerService.getAllCustomers()).thenReturn(customers);

        mockMvc.perform(get("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("John"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].firstName").value("Jane"));

        verify(customerService, times(1)).getAllCustomers();
    }

    @Test
    void testUpdateCustomer_Success() throws Exception {
        when(customerService.updateCustomer(eq(1L), any(CustomerDTO.class))).thenReturn(customerDTO);

        mockMvc.perform(put("/api/v1/customers/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customerDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"));

        verify(customerService, times(1)).updateCustomer(eq(1L), any(CustomerDTO.class));
    }

    @Test
    void testDeleteCustomer_Success() throws Exception {
        doNothing().when(customerService).deleteCustomer(1L);

        mockMvc.perform(delete("/api/v1/customers/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        verify(customerService, times(1)).deleteCustomer(1L);
    }

    @Test
    void testValidationForAge() throws Exception {
        CustomerDTO invalidDTO = new CustomerDTO();
        invalidDTO.setFirstName("John");
        invalidDTO.setLastName("Doe");
        invalidDTO.setAge(17); // Invalid: less than 18
        invalidDTO.setGender("male");
        invalidDTO.setMobileNumber("9876543210");
        invalidDTO.setEmail("john@example.com");

        mockMvc.perform(post("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.age").exists());
    }

    @Test
    void testValidationForGender() throws Exception {
        CustomerDTO invalidDTO = new CustomerDTO();
        invalidDTO.setFirstName("John");
        invalidDTO.setLastName("Doe");
        invalidDTO.setAge(30);
        invalidDTO.setGender("invalid"); // Invalid gender
        invalidDTO.setMobileNumber("9876543210");
        invalidDTO.setEmail("john@example.com");

        mockMvc.perform(post("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.gender").exists());
    }

    @Test
    void testValidationForMobileNumber() throws Exception {
        CustomerDTO invalidDTO = new CustomerDTO();
        invalidDTO.setFirstName("John");
        invalidDTO.setLastName("Doe");
        invalidDTO.setAge(30);
        invalidDTO.setGender("male");
        invalidDTO.setMobileNumber("987654321"); // Invalid: only 9 digits
        invalidDTO.setEmail("john@example.com");

        mockMvc.perform(post("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.mobileNumber").exists());
    }

    @Test
    void testValidationForEmail() throws Exception {
        CustomerDTO invalidDTO = new CustomerDTO();
        invalidDTO.setFirstName("John");
        invalidDTO.setLastName("Doe");
        invalidDTO.setAge(30);
        invalidDTO.setGender("male");
        invalidDTO.setMobileNumber("9876543210");
        invalidDTO.setEmail("invalid-email-format"); // Invalid email

        mockMvc.perform(post("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.email").exists());
    }
}
