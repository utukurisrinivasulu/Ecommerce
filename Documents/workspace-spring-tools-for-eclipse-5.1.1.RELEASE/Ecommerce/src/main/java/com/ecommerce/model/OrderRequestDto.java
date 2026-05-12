package com.ecommerce.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderRequestDto {
	private String orderTrackingnum;
	private Integer totalQuantity;
	private BigDecimal totalPrice;;
	private LocalDateTime deliveryDate;
	private String razorpayOrderid;
	private String razorpayPaymentId;
	private Long userId;
	private Long shippingAddressId;
	public String getOrderTrackingnum() {
		return orderTrackingnum;
	}
	public void setOrderTrackingnum(String orderTrackingnum) {
		this.orderTrackingnum = orderTrackingnum;
	}
	public Integer getTotalQuantity() {
		return totalQuantity;
	}
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}
	public BigDecimal getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(BigDecimal totalPrice) {
		this.totalPrice = totalPrice;
	}
	public LocalDateTime getDeliveryDate() {
		return deliveryDate;
	}
	public void setDeliveryDate(LocalDateTime deliveryDate) {
		this.deliveryDate = deliveryDate;
	}
	public String getRazorpayOrderid() {
		return razorpayOrderid;
	}
	public void setRazorpayOrderid(String razorpayOrderid) {
		this.razorpayOrderid = razorpayOrderid;
	}
	public String getRazorpayPaymentId() {
		return razorpayPaymentId;
	}
	public void setRazorpayPaymentId(String razorpayPaymentId) {
		this.razorpayPaymentId = razorpayPaymentId;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getShippingAddressId() {
		return shippingAddressId;
	}
	public void setShippingAddressId(Long shippingAddressId) {
		this.shippingAddressId = shippingAddressId;
	}
	@Override
	public String toString() {
		return "OrderRequestDto [orderTrackingnum=" + orderTrackingnum + ", totalQuantity=" + totalQuantity
				+ ", totalPrice=" + totalPrice + ", deliveryDate=" + deliveryDate + ", razorpayOrderid="
				+ razorpayOrderid + ", razorpayPaymentId=" + razorpayPaymentId + ", userId=" + userId
				+ ", shippingAddressId=" + shippingAddressId + "]";
	}
	public OrderRequestDto(String orderTrackingnum, Integer totalQuantity, BigDecimal totalPrice,
			LocalDateTime deliveryDate, String razorpayOrderid, String razorpayPaymentId, Long userId,
			Long shippingAddressId) {
		super();
		this.orderTrackingnum = orderTrackingnum;
		this.totalQuantity = totalQuantity;
		this.totalPrice = totalPrice;
		this.deliveryDate = deliveryDate;
		this.razorpayOrderid = razorpayOrderid;
		this.razorpayPaymentId = razorpayPaymentId;
		this.userId = userId;
		this.shippingAddressId = shippingAddressId;
	}
	public OrderRequestDto() {
		super();
	}
	

}
