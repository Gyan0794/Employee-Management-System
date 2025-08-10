package com.practice.ems.mapper;

import com.practice.ems.dto.EmployeeDto;
import com.practice.ems.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapEmployeeEntityToDto(Employee employee) {
        return new EmployeeDto(
                employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail()
        );
    }

    public static Employee mapEmployeeDtoToEntity(EmployeeDto employee) {
        return new Employee(
                employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail()
        );
    }
}
