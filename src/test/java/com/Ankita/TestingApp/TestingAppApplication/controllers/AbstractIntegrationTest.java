package com.Ankita.TestingApp.TestingAppApplication.controllers;


import com.Ankita.TestingApp.TestingAppApplication.TestContainerConfiguration;
import com.Ankita.TestingApp.TestingAppApplication.dto.EmployeeDto;
import com.Ankita.TestingApp.TestingAppApplication.entites.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

@AutoConfigureWebTestClient(timeout = "100000")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestContainerConfiguration.class)
public class AbstractIntegrationTest {

    @Autowired
     WebTestClient webTestClient;

        Employee testEmployee=Employee.builder()
                //.id(1L)
                .email("anuj@gmail.com")
                .name("Anuj")
                .salary(200L)
                .build();

        EmployeeDto testEmployeeDto=EmployeeDto.builder()
                // .id(1L)
                .email("anuj@gmail.com")
                .name("Anuj")
                .salary(200L)
                .build();



}
