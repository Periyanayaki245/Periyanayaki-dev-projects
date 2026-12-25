package com.example.exception;

import com.example.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeSaveException.class)
    public ResponseEntity<ErrorResponseDTO> handleEmployeeSaveException(EmployeeSaveException exception) {
        ErrorResponseDTO errorResponseDTO = ErrorResponseDTO.builder()
                .errorCode("EMP_500")
                .message("Unable to save Employee")
                .statusCode(500)
                .build();
        return new ResponseEntity<>(errorResponseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler({EmployeeNotFoundException.class, EmployeeDeleteException.class})
    public ResponseEntity<ErrorResponseDTO> handleNotFoundException(
            EmployeeNotFoundException ex) {

        ErrorResponseDTO error = ErrorResponseDTO.builder()
                .errorCode("EMP_404")
                .message(ex.getMessage())
                .statusCode(404)
                .build();

        return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND
        );
    }

}
