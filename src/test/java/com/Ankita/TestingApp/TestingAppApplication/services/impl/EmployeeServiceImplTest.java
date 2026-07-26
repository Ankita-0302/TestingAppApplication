package com.Ankita.TestingApp.TestingAppApplication.services.impl;

import com.Ankita.TestingApp.TestingAppApplication.TestContainerConfiguration;
import com.Ankita.TestingApp.TestingAppApplication.dto.EmployeeDto;
import com.Ankita.TestingApp.TestingAppApplication.entites.Employee;
import com.Ankita.TestingApp.TestingAppApplication.exceptions.ResourceNotFoundException;
import com.Ankita.TestingApp.TestingAppApplication.repositories.EmployeeRepository;
import com.Ankita.TestingApp.TestingAppApplication.services.EmployeeService;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.data.jpa.domain.AbstractPersistable_.id;


@SpringBootTest
@Import(TestContainerConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Spy
    private ModelMapper modelMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee  mockEmployee;

    private EmployeeDto mockEmployeeDto;


    @BeforeEach
    void setUp() {

        mockEmployee = Employee.builder()
                .id(1L)
                .email("anuj@gmail.com")
                .name("Anuj")
                .salary(200L)
                .build();
        mockEmployeeDto =modelMapper.map( mockEmployee, EmployeeDto.class);

    }

    @Test
    void testGetEmployeeById_WhenEmployeeIdIsPresent_ThenRetunEmployeeDto(){

        //assign
        Long id=mockEmployee.getId();
        Employee mockEmployee=Employee.builder()
                        .id(id)
                        .email("anuj@gmail.com")
                        .name("Anuj")
                        .salary(200L)
                        .build();
        when(employeeRepository.findById(id)).thenReturn(Optional.of(mockEmployee));


        //act
        EmployeeDto employeeDto=employeeService.getEmployeeById(id);


        //assert
        assertThat(employeeDto.getId()).isEqualTo(id);
        assertThat(employeeDto.getEmail()).isEqualTo(mockEmployee.getEmail());

        verify(employeeRepository,only()).findById(id);
    }

    @Test
    void testGetEmployeeById_whenEmployeeIsNotPresent_thenThrowException(){
        //arrange
        when(employeeRepository.findById(anyLong())).thenReturn(Optional.empty());

        // act and assert
        assertThatThrownBy(()->employeeService.getEmployeeById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Employee not found with id: 1");

        verify(employeeRepository).findById(1L);
   }


    @Test
    void testCreateNewEmployee_WhenValidEmployee_ThenCreateNewEmployee(){

        //assign
        when(employeeRepository.findByEmail(anyString())).thenReturn(List.of());
        when(employeeRepository.save(any(Employee.class))).thenReturn(mockEmployee);

        //act
        EmployeeDto employeeDto=employeeService.createNewEmployee(mockEmployeeDto);


        //assert


assertThat(employeeDto).isNotNull();
assertThat(employeeDto.getEmail()).isEqualTo(mockEmployeeDto.getEmail());
ArgumentCaptor<Employee> employeeArgumentCaptor = ArgumentCaptor.forClass(Employee.class);

verify(employeeRepository).save(employeeArgumentCaptor.capture());

Employee captureEmployee=employeeArgumentCaptor.getValue();
assertThat(captureEmployee.getEmail()).isEqualTo(mockEmployee.getEmail());

    }

    @Test
    void testCreateNewEmployee_whenAttemptingToCreateEmployeeWithExistingEmail_ThenThrowException(){
        //arrange
        when(employeeRepository.findByEmail(mockEmployeeDto.getEmail())).thenReturn(List.of(mockEmployee));

        //act and assert
        assertThatThrownBy(()->employeeService.createNewEmployee(mockEmployeeDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Employee already exists with email:: "+ mockEmployee.getEmail());

        verify(employeeRepository).findByEmail(mockEmployeeDto.getEmail());
        verify(employeeRepository,never()).save(any());
    }

    @Test
    void testUpdateEmployee_whenEmployeeDoesNotExists_thenThrowException(){

        //arrange
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        //act and assert
        assertThatThrownBy(()->employeeService.updateEmployee(1L,mockEmployeeDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Employee not found with id:1");

        verify(employeeRepository).findById(1L);
        verify(employeeRepository,never()).save(any());
      }


      @Test
      void testUpdateEmployee_whenAttempingToUpdateEmail_thenThrowException(){

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(mockEmployee));
        mockEmployeeDto.setName("Random");
        mockEmployeeDto.setEmail("random@gmail.com");

        // act and assert
        assertThatThrownBy(()->employeeService.updateEmployee(mockEmployeeDto.getId(),mockEmployeeDto))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("The email of the mployee cannot be updated");

          verify(employeeRepository).findById(1L);
          verify(employeeRepository,never()).save(any());
      }

      @Test
    void testUpdateEmployee_whenValidateEmployee_thenUpdateEmployee(){
        when(employeeRepository.findById(mockEmployeeDto.getId())).thenReturn(Optional.of(mockEmployee));
        mockEmployeeDto.setName("Random name");
        mockEmployeeDto.setSalary(199L);


        Employee newEmployee=modelMapper.map(mockEmployeeDto, Employee.class);
        when(employeeRepository.save(any(Employee.class))).thenReturn(newEmployee);

        //act
          EmployeeDto updatedEmployeeDto=employeeService.updateEmployee(mockEmployeeDto.getId(),mockEmployeeDto);


          assertThat(updatedEmployeeDto).isEqualTo(mockEmployeeDto);

          verify(employeeRepository).findById(1L);
          verify(employeeRepository).save(any());
    }

    @Test
    void testDeleteEmployee_whenEmployeeDoesNotExists_thenThrowException(){

        when(employeeRepository.existsById(1L)).thenReturn(false);

        //act
        assertThatThrownBy(()->employeeService.deleteEmployee(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("employee not found with id:" +1L);

        verify(employeeRepository,never()).deleteById(anyLong());

    }

    @Test
    void testDeleteEmployee_whenEmployeeIsValid_thenDeleteEmployee(){
       //arrange
       when(employeeRepository.existsById(1L)).thenReturn(true);

       assertThatCode(()->employeeService.deleteEmployee(1L))
               .doesNotThrowAnyException();

       verify(employeeRepository).deleteById(1L);


    }

}