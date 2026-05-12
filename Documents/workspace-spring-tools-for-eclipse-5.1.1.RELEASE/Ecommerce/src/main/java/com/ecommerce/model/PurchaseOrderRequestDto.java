package com.ecommerce.model;

import java.util.List;

public class PurchaseOrderRequestDto {
private UserDto user;
private ShippingAddressDto shippingAddress;
private OrderRequestDto order;
private List<OrderItemsRequestDto>orderItems;
public UserDto getUser() {
	return user;
}
public void setUser(UserDto user) {
	this.user = user;
}
public ShippingAddressDto getShippingAddress() {
	return shippingAddress;
}
public void setShippingAddress(ShippingAddressDto shippingAddress) {
	this.shippingAddress = shippingAddress;
}
public OrderRequestDto getOrder() {
	return order;
}
public void setOrder(OrderRequestDto order) {
	this.order = order;
}
public List<OrderItemsRequestDto> getOrderItems() {
	return orderItems;
}
public void setOrderItems(List<OrderItemsRequestDto> orderItems) {
	this.orderItems = orderItems;
}
@Override
public String toString() {
	return "PurchaseOrderRequestDto [user=" + user + ", shippingAddress=" + shippingAddress + ", order=" + order
			+ ", orderItems=" + orderItems + "]";
}
public PurchaseOrderRequestDto(UserDto user, ShippingAddressDto shippingAddress, OrderRequestDto order,
		List<OrderItemsRequestDto> orderItems) {
	super();
	this.user = user;
	this.shippingAddress = shippingAddress;
	this.order = order;
	this.orderItems = orderItems;
}
public PurchaseOrderRequestDto() {
	super();
}

}
