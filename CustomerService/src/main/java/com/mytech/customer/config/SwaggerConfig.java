package com.mytech.customer.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Customer Management API",
                version = "1.0.0",
                description = "REST API for managing customers with CRUD operations",
                contact = @Contact(
                        name = "MyTech Support",
                        email = "support@mytech.com"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:1234",
                        description = "Development Server"
                )
        }
)
public class SwaggerConfig {
}
