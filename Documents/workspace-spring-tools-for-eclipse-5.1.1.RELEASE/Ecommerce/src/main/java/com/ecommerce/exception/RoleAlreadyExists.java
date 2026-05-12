package com.ecommerce.exception;

public class RoleAlreadyExists extends RuntimeException {
public RoleAlreadyExists(String msg)
{
super(msg);	
}
}
