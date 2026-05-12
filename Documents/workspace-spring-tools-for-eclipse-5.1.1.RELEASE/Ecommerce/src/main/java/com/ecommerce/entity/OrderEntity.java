package com.ecommerce.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="ORDERS")
public class OrderEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long orderId;
	private String orderTrackingnum;
	private Integer totalQuantity;
	private BigDecimal totalPrice;
	private LocalDateTime deliveryDate;
	private String razorpayOrderid;
	private String razorpayPaymentId;
	@ManyToOne
	@JoinColumn(name="user_id",referencedColumnName="userId")
	private UserEntity user;
	@ManyToOne
	@JoinColumn(name="shipping_addrs_id",referencedColumnName="addrsId")
	private ShippingAddressEntity shippingAdress;
	@CreationTimestamp
private LocalDateTime createDate;
	@UpdateTimestamp
private LocalDateTime updateDate;
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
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
	public UserEntity getUser() {
		return user;
	}
	public void setUser(UserEntity user) {
		this.user = user;
	}
	public ShippingAddressEntity getShippingAdress() {
		return shippingAdress;
	}
	public void setShippingAdress(ShippingAddressEntity shippingAdress) {
		this.shippingAdress = shippingAdress;
	}
	public LocalDateTime getCreateDate() {
		return createDate;
	}
	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}
	public LocalDateTime getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}
	@Override
	public String toString() {
		return "OrderEntity [orderId=" + orderId + ", orderTrackingnum=" + orderTrackingnum + ", totalQuantity="
				+ totalQuantity + ", totalPrice=" + totalPrice + ", deliveryDate=" + deliveryDate + ", razorpayOrderid="
				+ razorpayOrderid + ", razorpayPaymentId=" + razorpayPaymentId + ", user=" + user + ", shippingAdress="
				+ shippingAdress + ", createDate=" + createDate + ", updateDate=" + updateDate + "]";
	}
	public OrderEntity(Long orderId, String orderTrackingnum, Integer totalQuantity, BigDecimal totalPrice,
			LocalDateTime deliveryDate, String razorpayOrderid, String razorpayPaymentId, UserEntity user,
			ShippingAddressEntity shippingAdress, LocalDateTime createDate, LocalDateTime updateDate) {
		super();
		this.orderId = orderId;
		this.orderTrackingnum = orderTrackingnum;
		this.totalQuantity = totalQuantity;
		this.totalPrice = totalPrice;
		this.deliveryDate = deliveryDate;
		this.razorpayOrderid = razorpayOrderid;
		this.razorpayPaymentId = razorpayPaymentId;
		this.user = user;
		this.shippingAdress = shippingAdress;
		this.createDate = createDate;
		this.updateDate = updateDate;
	}
	public OrderEntity() {
		super();
	}
	
}
