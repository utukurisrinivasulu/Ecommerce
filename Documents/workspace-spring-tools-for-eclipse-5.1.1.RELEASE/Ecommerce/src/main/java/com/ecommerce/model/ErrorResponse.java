package com.ecommerce.model;

import java.util.HashMap;

public class ErrorResponse {
private Integer statusCode;
private String status;
private String message;
private HashMap<String,Object>list;
public Integer getStatusCode() {
	return statusCode;
}
public void setStatusCode(Integer statusCode) {
	this.statusCode = statusCode;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public String getMessage() {
	return message;
}
public void setMessage(String message) {
	this.message = message;
}
public HashMap<String, Object> getList() {
	return list;
}
public void setList(HashMap<String, Object> list) {
	this.list = list;
}
@Override
public String toString() {
	return "ErrorResponse [statusCode=" + statusCode + ", status=" + status + ", message=" + message + ", list=" + list
			+ "]";
}
public ErrorResponse(Integer statusCode, String status, String message, HashMap<String, Object> list) {
	super();
	this.statusCode = statusCode;
	this.status = status;
	this.message = message;
	this.list = list;
}
public ErrorResponse() {
	super();
}

}
