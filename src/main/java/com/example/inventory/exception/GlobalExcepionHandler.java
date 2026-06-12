package com.example.inventory.exception;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExcepionHandler {

	@ExceptionHandler(exception = ErrorDetail.class)
	public ResponseEntity<ErrorDetail> errorDetailException(ErrorDetail errorDetail) {

		return new ResponseEntity<ErrorDetail>(errorDetail, HttpStatus.INTERNAL_SERVER_ERROR);

	}

	@ExceptionHandler(exception = NoSuchElementException.class)
	public ResponseEntity<ErrorDetail> noSuchElementExceptionException(NoSuchElementException noSuchElementException) {

		return new ResponseEntity<ErrorDetail>(new ErrorDetail(noSuchElementException.getMessage()),
				HttpStatus.INTERNAL_SERVER_ERROR);

	}

}
