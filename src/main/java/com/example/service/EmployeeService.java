package com.example.service;

import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;
import org.springframework.data.domain.Page;


public interface EmployeeService {

     EmployeeResponseDTO save(Employee employee);

     EmployeeResponseDTO getEmployee(Long id);

     Page<EmployeeResponseDTO> findAllEmployees(int page, int size);

     void deleteEmployee(Long id);

     EmployeeResponseDTO updateEmployee(Long id, Employee employee);
}
