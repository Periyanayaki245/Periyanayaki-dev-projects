package com.example.serviceimpl;

import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;
import com.example.exception.EmployeeDeleteException;
import com.example.exception.EmployeeNotFoundException;
import com.example.exception.EmployeeSaveException;
import com.example.repository.EmployeeRepository;
import com.example.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeResponseDTO save(Employee employee) {
        try {
            Employee savedEmployee = employeeRepository.save(employee);
            return EmployeeResponseDTO.builder()
                    .id(savedEmployee.getId())
                    .name(savedEmployee.getName())
                    .salary(savedEmployee.getSalary())
                    .dept(savedEmployee.getDept()).build();
        } catch (DataAccessException ex) {
            throw new EmployeeSaveException("Unable to save Employee", ex);
        }
    }

    @Override
    public EmployeeResponseDTO getEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee not found exception:" + id)
                );
        return EmployeeResponseDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .salary(employee.getSalary())
                .dept(employee.getDept()).build();
    }

    @Override
    public Page<EmployeeResponseDTO> findAllEmployees(int page, int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);

            Page<Employee> employee1 = employeeRepository.findAll(pageable);
            System.out.println("Requested page: " + page);
            System.out.println("Requested size: " + size);
            System.out.println("Total records: " + employee1.getTotalElements());
            System.out.println("Current page records: " + employee1.getNumberOfElements());

            if (employee1.isEmpty()) {
                throw new EmployeeNotFoundException("Employee not found exception");
            }
            return employee1
                    .map(employee ->  EmployeeResponseDTO.builder()
                            .id(employee.getId())
                            .name(employee.getName())
                            .salary(employee.getSalary())
                            .dept(employee.getDept()).build());
        } catch (DataAccessException ex) {
        throw new RuntimeException("Unable to fetch Employee", ex);        }
    }

    @Override
    public void deleteEmployee(Long id) {
        validateEmployeeId(id);
        Employee employee=employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found exception"+id));

        try{
            employeeRepository.delete(employee);
        }catch(DataIntegrityViolationException ex){
            throw new EmployeeDeleteException("Unable to delete Employee: "+id,ex);
        }catch(DataAccessException ex){
            throw new EmployeeDeleteException("Unable to delete Employee: "+id,ex);
        }
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, Employee employee) {
        validateEmployeeId(id);
        Employee existingEmployee = employeeRepository.findById(id).orElseThrow(() ->
                new EmployeeNotFoundException("Employee not found exception:" + id));
        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setDept(employee.getDept());

        Employee updatedEmployee=employeeRepository.save(existingEmployee);

        return EmployeeResponseDTO.builder()
                .dept(updatedEmployee.getDept())
                .name(updatedEmployee.getName())
                .salary(updatedEmployee.getSalary()).build();
    }
    private void validateEmployeeId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Employee ID must be a positive number"
            );
        }
    }
}