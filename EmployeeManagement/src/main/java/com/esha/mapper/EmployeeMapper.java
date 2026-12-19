package com.esha.mapper;

import com.esha.dto.EmployeeDto;
import com.esha.entity.Employee;

public class EmployeeMapper {//convert Entity to Dto databse object to api object

    public static EmployeeDto maptoEmployeeDto(Employee employee)
    {
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    public static Employee mapToEmployee(EmployeeDto employeeDto)//convert sto to entity
    {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }

}
