package com.alpha.theaterservice.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import com.alpha.theaterservice.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExcepetionHandeler {

	// one place that builds every response, so body status and HTTP status always match
	private ResponseEntity<ResponseStructure<String>> build(HttpStatus status, String message, String data) {
		ResponseStructure<String> rs = new ResponseStructure<>();
		rs.setStatusCode(status.value());
		rs.setMessage(message);
		rs.setData(data);
		return new ResponseEntity<>(rs, status);
	}

	// ---------- theater ----------
	@ExceptionHandler(TheaterAlreadyExistWithContactException.class)
	public ResponseEntity<ResponseStructure<String>> handleTheaterAlreadyExist() {
		return build(HttpStatus.CONFLICT, "Theater Already Exists", "Already exists with this contact no");
	}

	@ExceptionHandler(TheaterNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleTheaterNotFound() {
		return build(HttpStatus.NOT_FOUND, "Theater Not Found", "Theater Not Found");
	}

	// ---------- movie ----------
	@ExceptionHandler(MovieAlreadyExistException.class)
	public ResponseEntity<ResponseStructure<String>> handleMovieAlreadyExist() {
		return build(HttpStatus.CONFLICT, "Movie Already Exists", "Movie is already present");
	}

	@ExceptionHandler(MovieNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleMovieNotFound() {
		return build(HttpStatus.NOT_FOUND, "Movie Not Found", "Movie not present in db");
	}

	// ---------- show ----------
	@ExceptionHandler(ShowAlreadyExistsException.class)
	public ResponseEntity<ResponseStructure<String>> handleShowAlreadyExists() {
		return build(HttpStatus.CONFLICT, "Show Already Exists", "Show already exists in this theater");
	}

	@ExceptionHandler(ShowNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleShowNotFound() {
		return build(HttpStatus.NOT_FOUND, "Show Not Found", "Show not found");
	}

	@ExceptionHandler(ShowNotActiveException.class)
	public ResponseEntity<ResponseStructure<String>> handleShowNotActive(ShowNotActiveException e) {
		return build(HttpStatus.CONFLICT, "Show Not Active", e.getMessage());
	}

	@ExceptionHandler(InvalidShowStatusException.class)
	public ResponseEntity<ResponseStructure<String>> handleInvalidShowStatus(InvalidShowStatusException e) {
		return build(HttpStatus.BAD_REQUEST, "Invalid Show Status", e.getMessage());
	}

	@ExceptionHandler(InvalidShowDateException.class)
	public ResponseEntity<ResponseStructure<String>> handleInvalidShowDate(InvalidShowDateException e) {
		return build(HttpStatus.BAD_REQUEST, "Invalid Show Date", e.getMessage());
	}

//	@ExceptionHandler(InvalidSeatCapacityException.class)
//	public ResponseEntity<ResponseStructure<String>> handleInvalidCapacity(InvalidSeatCapacityException e) {
//		return build(HttpStatus.BAD_REQUEST, "Invalid Seat Capacity", e.getMessage());
//	}

	@ExceptionHandler(DeletionNotAllowedException.class)
	public ResponseEntity<ResponseStructure<String>> handleDeletionNotAllowed(DeletionNotAllowedException e) {
		return build(HttpStatus.CONFLICT, "Deletion Not Allowed", e.getMessage());
	}

	// ---------- seat ----------
	@ExceptionHandler(SeatNotAvailableException.class)
	public ResponseEntity<ResponseStructure<String>> handleSeatNotAvailable(SeatNotAvailableException e) {
		return build(HttpStatus.CONFLICT, "Seat Not Available", e.getMessage());
	}

	@ExceptionHandler(SeatNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleSeatNotFound(SeatNotFoundException e) {
		return build(HttpStatus.NOT_FOUND, "Seat Not Found", e.getMessage());
	}

	@ExceptionHandler(SeatAlreadySelectedException.class)
	public ResponseEntity<ResponseStructure<String>> handleSeatAlreadySelected(SeatAlreadySelectedException e) {
		return build(HttpStatus.CONFLICT, "Seat Already Selected", e.getMessage());
	}

	// ---------- validation (now returns HTTP 400) ----------
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ResponseStructure<Map<String, String>>> handleValidation(MethodArgumentNotValidException ex) {

		Map<String, String> map = new HashMap<>();
		for (ObjectError error : ex.getAllErrors()) {
			String field = (error instanceof FieldError fe) ? fe.getField() : error.getObjectName();
			map.put(field, error.getDefaultMessage());
		}

		ResponseStructure<Map<String, String>> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
		rs.setMessage("Data Validation Failed, ERROR COUNT: " + ex.getErrorCount());
		rs.setData(map);

		return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
	}

	// validation on request params, e.g. @Positive int id
	@ExceptionHandler(HandlerMethodValidationException.class)
	public ResponseEntity<ResponseStructure<Map<String, String>>> handleParamValidation(HandlerMethodValidationException ex) {

		Map<String, String> map = new HashMap<>();
		ex.getParameterValidationResults().forEach(result ->
				result.getResolvableErrors().forEach(error ->
						map.put(result.getMethodParameter().getParameterName(), error.getDefaultMessage())));

		ResponseStructure<Map<String, String>> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
		rs.setMessage("Request Validation Failed");
		rs.setData(map);

		return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
	}
}