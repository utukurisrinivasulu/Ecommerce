package com.ecommerce.service;

import com.ecommerce.model.LoginRequestDto;
import com.ecommerce.model.ResetPwdDto;
import com.ecommerce.model.ShippingAddressDto;
import com.ecommerce.model.ShippingResponseDto;
import com.ecommerce.model.UserDto;
import com.ecommerce.model.UserResponse;
import com.ecommerce.model.UserResponseDto;

public interface UserService {
	public UserResponseDto saveUser(UserDto userDto);
	public UserResponse login(LoginRequestDto loginDto);
	public ResetPwdDto resetPassword(ResetPwdDto resetPwdDto);
	public UserResponseDto getUserByEmail(String email);
	public ShippingResponseDto deleteShippingAddress(Integer shippingAddressId);
	public ShippingResponseDto saveAddress(Integer userId,ShippingAddressDto dto);


}
