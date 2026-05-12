package com.ecommerce.exception;

public class RoleAndNameRequired extends RuntimeException {
	public RoleAndNameRequired(String msg)
	{
		super(msg);
	}

}
