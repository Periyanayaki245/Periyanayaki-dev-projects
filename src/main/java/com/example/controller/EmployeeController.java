package com.example.controller;

import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;
import com.example.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<EmployeeResponseDTO> save(@RequestBody @Valid Employee employee){
        EmployeeResponseDTO employeeResponseDTO =
                employeeService.save(employee);
            return ResponseEntity.status(HttpStatus.CREATED).body(employeeResponseDTO);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployee(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployee(id));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees(
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "5")int size) {
        Page<EmployeeResponseDTO> content = employeeService.findAllEmployees(page,size);
        return ResponseEntity.status(HttpStatus.OK).body(content.getContent());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(@PathVariable Long id, @RequestBody @Valid Employee employee){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.updateEmployee(id,employee));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
