package com.ecommerce.controller;

import java.net.HttpURLConnection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.model.LoginRequestDto;
import com.ecommerce.model.ResetPwdDto;
import com.ecommerce.model.ResponseMessage;
import com.ecommerce.model.ShippingAddressDto;
import com.ecommerce.model.ShippingResponseDto;
import com.ecommerce.model.UserDto;
import com.ecommerce.model.UserResponse;
import com.ecommerce.model.UserResponseDto;
import com.ecommerce.service.UserService;
import com.ecommerce.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="UserRestController",description="Register,Read,update and delete")
public class UserControllers {
	@Autowired
	private UserService userService;
private static final Logger log=LoggerFactory.getLogger(UserControllers.class);
@PostMapping("/create1")
public ResponseEntity<ResponseMessage>createuser(@RequestBody UserDto userDto)
{
	UserResponseDto saveUser = userService.saveUser(userDto);
	return ResponseEntity.status(HttpURLConnection.HTTP_CREATED)
			.body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCESS,"User created successfully",saveUser));
	
	}
@PostMapping("/logins")
public ResponseEntity<ResponseMessage>login(@RequestBody LoginRequestDto loginDto)
{
	UserResponse login = userService.login(loginDto);
	return ResponseEntity.status(HttpURLConnection.HTTP_OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Login successful",login));
	}
@PutMapping("/reset")
public ResponseEntity<ResponseMessage>resetPassword(@RequestBody ResetPwdDto dto)
{
	ResetPwdDto resetPassword = userService.resetPassword(dto);
	return ResponseEntity.status(HttpURLConnection.HTTP_OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Password reset successful",resetPassword));
}
@PostMapping("/saveAddress")
public ResponseEntity<ResponseMessage> saveAddress(
        @RequestParam Integer userId,
        @RequestBody ShippingAddressDto dto)
{
	  ShippingResponseDto response = userService.saveAddress(userId, dto);
	  return ResponseEntity.status(HttpURLConnection.HTTP_CREATED)
              .body(new ResponseMessage(
                      HttpURLConnection.HTTP_CREATED,
                      Constants.SUCESS,
                      "Address saved successfully",
                      response
              ));
}
    
}