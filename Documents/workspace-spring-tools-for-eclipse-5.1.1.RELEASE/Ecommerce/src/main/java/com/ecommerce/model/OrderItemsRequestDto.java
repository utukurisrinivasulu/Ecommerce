package com.ecommerce.model;

import java.math.BigDecimal;

public class OrderItemsRequestDto {

	private String imageUrl;
	private BigDecimal unitPrice;
	private Integer quantity;
	private Long productId;
	private Long orderId;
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
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	@Override
	public String toString() {
		return "OrderItemsRequestDto [imageUrl=" + imageUrl + ", unitPrice=" + unitPrice + ", quantity=" + quantity
				+ ", productId=" + productId + ", orderId=" + orderId + "]";
	}
	public OrderItemsRequestDto(String imageUrl, BigDecimal unitPrice, Integer quantity, Long productId, Long orderId) {
		super();
		this.imageUrl = imageUrl;
		this.unitPrice = unitPrice;
		this.quantity = quantity;
		this.productId = productId;
		this.orderId = orderId;
	}
	public OrderItemsRequestDto() {
		super();
	}
	
}
