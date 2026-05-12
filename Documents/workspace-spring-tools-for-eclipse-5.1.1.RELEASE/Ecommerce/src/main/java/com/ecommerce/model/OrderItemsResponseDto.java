package com.ecommerce.model;

import java.math.BigDecimal;

public class OrderItemsResponseDto {
private Long orderItemId;
private Long productId;
private String name;
private String imageUrl;
private BigDecimal unitPrice;
private Integer quantity;
private BigDecimal totalPrice;
public Long getOrderItemId() {
	return orderItemId;
}
public void setOrderItemId(Long orderItemId) {
	this.orderItemId = orderItemId;
}
public Long getProductId() {
	return productId;
}
public void setProductId(Long productId) {
	this.productId = productId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getImageUrl() {
	return imageUrl;
}
public void setImageUrl(String imageUrl) {
	this.imageUrl = imageUrl;
}
public BigDecimal getUnitPrice() {
	return unitPrice;
}
public void setUnitPrice(BigDecimal unitPrice) {
	this.unitPrice = unitPrice;
}
public Integer getQuantity() {
	return quantity;
}
public void setQuantity(Integer quantity) {
	this.quantity = quantity;
}
public BigDecimal getTotalPrice() {
	return totalPrice;
}
public void setTotalPrice(BigDecimal totalPrice) {
	this.totalPrice = totalPrice;
}
@Override
public String toString() {
	return "OrderItemsResponseDto [orderItemId=" + orderItemId + ", productId=" + productId + ", name=" + name
			+ ", imageUrl=" + imageUrl + ", unitPrice=" + unitPrice + ", quantity=" + quantity + ", totalPrice="
			+ totalPrice + "]";
}
public OrderItemsResponseDto(Long orderItemId, Long productId, String name, String imageUrl, BigDecimal unitPrice,
		Integer quantity, BigDecimal totalPrice) {
	super();
	this.orderItemId = orderItemId;
	this.productId = productId;
	this.name = name;
	this.imageUrl = imageUrl;
	this.unitPrice = unitPrice;
	this.quantity = quantity;
	this.totalPrice = totalPrice;
}
public OrderItemsResponseDto() {
	super();
}

}
