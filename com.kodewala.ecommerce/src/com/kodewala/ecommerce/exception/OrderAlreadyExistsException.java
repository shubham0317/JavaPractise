package com.kodewala.ecommerce.exception;

public class OrderAlreadyExistsException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public OrderAlreadyExistsException(String msg) {
		super(msg);
	}

}
