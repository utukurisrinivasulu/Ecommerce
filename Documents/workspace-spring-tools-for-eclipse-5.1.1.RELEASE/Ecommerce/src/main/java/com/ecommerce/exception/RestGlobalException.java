package com.ecommerce.exception;

import java.net.HttpURLConnection;
import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.ecommerce.model.ErrorResponse;
import com.ecommerce.model.ResponseMessage;
import com.ecommerce.utility.Constants;

@ControllerAdvice
public class RestGlobalException {
	@ExceptionHandler(RoleAndNameRequired.class)
public ResponseEntity<Object>handlernull(RoleAndNameRequired ee)
{
	HashMap<String,Object>details=new HashMap<>();
	details.put("error", "Roles and name is required");
	details.put("message",ee.getMessage());
	details.put("timestamp",System.currentTimeMillis());
	ErrorResponse erroRes=new ErrorResponse(HttpURLConnection.HTTP_BAD_REQUEST,
			Constants.FAILURE,"empty",details
			);
	return new ResponseEntity<>(erroRes,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(RoleAlreadyExists.class)
	public ResponseEntity<Object>duplicateMethod(RoleAlreadyExists e1)
	{
		HashMap<String,Object>details=new HashMap<>();
		details.put("error", "Roles already exists");
		details.put("message", e1.getMessage());
		details.put("timestamp", System.currentTimeMillis());
		ErrorResponse erroRes=new ErrorResponse(
				HttpURLConnection.HTTP_BAD_REQUEST,
				Constants.FAILED,"duplicated exissts",details
				);
		return new ResponseEntity<>(erroRes,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(NoDataIsPresent.class)
	public ResponseEntity<Object>EmptyselectData(NoDataIsPresent e2)
	{
		HashMap<String,Object>details=new HashMap<>();
		details.put("error", "Data is in empty");
		details.put("message", e2.getMessage());
		details.put("timestamp", System.currentTimeMillis());
		ErrorResponse errorRes=new ErrorResponse(
				HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,
				"Data is not required",details
				);
		return new ResponseEntity<>(errorRes,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Object>handleBadrequest(Exception e)
	{
		HashMap<String,Object>details=new HashMap<>();
		details.put("error", "Data is invalid");
		details.put("message", e.getMessage());
		details.put("timestamp", System.currentTimeMillis());
		ErrorResponse errorRes=new ErrorResponse(
				HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,
				e.getMessage(),details
				);
		return new ResponseEntity<>(errorRes,HttpStatus.BAD_REQUEST);
	}
}
