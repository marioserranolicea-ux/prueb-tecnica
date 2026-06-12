package com.example.inventory.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorDetail extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2954212531556921737L;

	private String message;

}
