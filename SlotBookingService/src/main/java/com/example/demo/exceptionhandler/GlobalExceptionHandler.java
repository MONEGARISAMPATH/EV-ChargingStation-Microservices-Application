package com.example.demo.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.response.ApiResponse;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
	 @ExceptionHandler(IllegalArgumentException.class)
	    public ResponseEntity<ApiResponse> bad(IllegalArgumentException ex) {
	        return ResponseEntity.badRequest().body(new ApiResponse(400, ex.getMessage(), null));
	    }
	    @ExceptionHandler(org.springframework.orm.ObjectOptimisticLockingFailureException.class)
	    public ResponseEntity<ApiResponse> conflict(ObjectOptimisticLockingFailureException ex) {
	        return ResponseEntity.status(HttpStatus.CONFLICT)
	                .body(new ApiResponse(409, "Concurrent booking detected. Please retry.", null));
	    }
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiResponse> generic(Exception ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse(500, "Internal server error: " + ex.getMessage(), null));
	    }


	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException e) {
		Map<String, String> errors = new HashMap<>();
		e.getBindingResult().getAllErrors().forEach(error -> errors
				.put(((org.springframework.validation.FieldError) error).getField(), error.getDefaultMessage()));
		return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}


	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
		if (ex.getRequiredType() == LocalDate.class) {
			return ResponseEntity.badRequest().body(
					new ApiResponse(400, "Invalid date format. Please use YYYY-MM-DD format (e.g., 2025-08-17).", null)
			);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
				new ApiResponse(400, "Invalid input: " + ex.getMessage(), null)
		);
	}

}
