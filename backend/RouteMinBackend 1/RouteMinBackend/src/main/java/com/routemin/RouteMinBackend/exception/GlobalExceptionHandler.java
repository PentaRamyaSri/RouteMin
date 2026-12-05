
package com.routemin.RouteMinBackend.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	/*
	 * Handles Report related errors
	 */
	@ExceptionHandler(ReportGenerationException.class)
	public ResponseEntity<String> handleReportGenerationException(ReportGenerationException ex) {

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
	}

	
	@ExceptionHandler(ReportNotFoundException.class)
	public ResponseEntity<String> handleReportNotFoundException(ReportNotFoundException ex) {

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {

		List<String> validationErrors = ex.getBindingResult().getFieldErrors().stream()
				.map(fieldError -> fieldError.getField() + " : " + fieldError.getDefaultMessage()).toList();

		ErrorResponse errorResponse = ErrorResponse.builder().timestamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value()).error("Validation Failed").errors(validationErrors).build();

		return ResponseEntity.badRequest().body(errorResponse);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {

		ErrorResponse errorResponse = ErrorResponse.builder().timestamp(LocalDateTime.now())
				.status(HttpStatus.BAD_REQUEST.value()).error("Invalid Request").errors(List.of(getReadableMessage(ex)))
				.build();

		return ResponseEntity.badRequest().body(errorResponse);
	}

	@ExceptionHandler(WarehouseNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleWarehouseNotFoundException(WarehouseNotFoundException ex) {

		Map<String, Object> response = new HashMap<>();

		response.put("timestamp", LocalDateTime.now());
		response.put("status", HttpStatus.NOT_FOUND.value());
		response.put("error", "Not Found");
		response.put("message", ex.getMessage());

		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(DuplicateWarehouseException.class)
	public ResponseEntity<Map<String, Object>> handleDuplicateWarehouseException(DuplicateWarehouseException ex) {

		Map<String, Object> response = new HashMap<>();

		response.put("timestamp", LocalDateTime.now());
		response.put("status", HttpStatus.CONFLICT.value());
		response.put("error", "Conflict");
		response.put("message", ex.getMessage());

		return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}

	private String getReadableMessage(HttpMessageNotReadableException ex) {

		Throwable cause = ex.getMostSpecificCause();
		if (cause != null) {
			String message = cause.getMessage();
			if (message.contains("AlgorithmType")) {
				return "Invalid algorithm. Supported values are: NWCR, LCM, VAM.";
			}
		}

		return "Malformed JSON request or invalid field value.";
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {

		Map<String, Object> response = new HashMap<>();

		response.put("timestamp", LocalDateTime.now());
		response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

		response.put("error", "Internal Server Error");

		response.put("message", ex.getMessage());

		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	public static class DuplicateWarehouseException extends RuntimeException {

		public DuplicateWarehouseException() {
			super("Warehouse already exists.");
		}

		public DuplicateWarehouseException(String message) {
			super(message);
		}

		public DuplicateWarehouseException(String warehouseCode, boolean isCode) {

			super("Warehouse with code '" + warehouseCode + "' already exists.");
		}

		public DuplicateWarehouseException(String warehouseName, String location) {

			super("Warehouse '" + warehouseName + "' already exists in location '" + location + "'.");
		}

		public DuplicateWarehouseException(String message, Throwable cause) {

			super(message, cause);
		}
	}

	public static class WarehouseNotFoundException extends RuntimeException {

		public WarehouseNotFoundException() {
			super("Warehouse not found.");
		}

		public WarehouseNotFoundException(String message) {
			super(message);
		}

		public WarehouseNotFoundException(Long id) {

			super("Warehouse not found with ID: " + id);
		}

		public WarehouseNotFoundException(String field, String value) {

			super("Warehouse not found with " + field + ": " + value);
		}

		public WarehouseNotFoundException(String message, Throwable cause) {

			super(message, cause);
		}
	}

	@ExceptionHandler(DuplicateReportException.class)
	public ResponseEntity<Map<String, Object>> handleDuplicateReportException(
	        DuplicateReportException ex) {

	    Map<String, Object> response = new HashMap<>();

	    response.put("timestamp", LocalDateTime.now());
	    response.put("status", HttpStatus.CONFLICT.value());
	    response.put("error", "Conflict");
	    response.put("message", ex.getMessage());

	    return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}

    @ExceptionHandler(FactoryAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleFactoryAlreadyExists(
            FactoryAlreadyExistsException ex) {

        ErrorResponse response = new ErrorResponse();

        response.setError("FACTORY_ALREADY_EXISTS");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(HttpStatus.CONFLICT.value());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    @ExceptionHandler(WarehouseAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleWarehouseAlreadyExists(
            WarehouseAlreadyExistsException ex) {

        ErrorResponse response = new ErrorResponse();

        response.setError("WAREHOUSE_ALREADY_EXISTS");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(HttpStatus.CONFLICT.value());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    @ExceptionHandler(AlgorithmNotAllowedException.class)
    public ResponseEntity<ErrorResponse> handleAlgorithmNotAllowed(
            AlgorithmNotAllowedException ex) {

        ErrorResponse response = new ErrorResponse();

        response.setError("ALGORITHM_NOT_ALLOWED");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(HttpStatus.FORBIDDEN.value());

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(response);
    }

    @ExceptionHandler(InsufficientCreditsException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientCredits(
            InsufficientCreditsException ex) {

        ErrorResponse response = new ErrorResponse();

        response.setError("INSUFFICIENT_CREDITS");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(HttpStatus.PAYMENT_REQUIRED.value());

        return ResponseEntity
                .status(HttpStatus.PAYMENT_REQUIRED)
                .body(response);
    }

    @ExceptionHandler(NoActiveSubscriptionException.class)
    public ResponseEntity<ErrorResponse> handleNoSubscription(
            NoActiveSubscriptionException ex) {

        ErrorResponse response = new ErrorResponse();

        response.setError("NO_ACTIVE_SUBSCRIPTION");
        response.setMessage(ex.getMessage());
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(HttpStatus.FORBIDDEN.value());

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(response);
    }

}
