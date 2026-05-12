package com.ecommerce.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="ORDER_ITEMS")
public class OrderItemsEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long orderItemId;
private String imageUrl;
private BigDecimal unitPrice;
private Integer quantity;
@ManyToOne
private productEntity product;
@ManyToOne
@JoinColumn(name="product_id",referencedColumnName="productId")
@JoinColumn(name="order_id",referencedColumnName="orderId")
private OrderEntity order;
public Long getOrderItemId() {
	return orderItemId;
}
public void setOrderItemId(Long orderItemId) {
	this.orderItemId = orderItemId;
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
public productEntity getProduct() {
	return product;
}
public void setProduct(productEntity product) {
	this.product = product;
}
public OrderEntity getOrder() {
	return order;
}
public void setOrder(OrderEntity order) {
	this.order = order;
}
@Override
public String toString() {
	return "OrderItemsEntity [orderItemId=" + orderItemId + ", imageUrl=" + imageUrl + ", unitPrice=" + unitPrice
			+ ", quantity=" + quantity + ", product=" + product + ", order=" + order + "]";
}
public OrderItemsEntity(Long orderItemId, String imageUrl, BigDecimal unitPrice, Integer quantity,
		productEntity product, OrderEntity order) {
	super();
	this.orderItemId = orderItemId;
	this.imageUrl = imageUrl;
	this.unitPrice = unitPrice;
	this.quantity = quantity;
	this.product = product;
	this.order = order;
}
public OrderItemsEntity() {
	super();
}


}
