package com.ecommerce.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

public class OrderResponseDto {
	private Long orderId;
	private String orderTrackingnum;
	private Integer totalQuantity;
	private BigDecimal totalPrice;
	private LocalDateTime deliveryDate;
	private String razorpayOrderid;
	private String razorpayPaymentId;
	private LocalDateTime createDate;
    private LocalDateTime updateDate;
    private Long userId;
    private String userName;
    private String email;
    private Long phno;
    private Set<String> roles;

    // SHIPPING ADDRESS DETAILS
    private Integer addrsId;
    private String houseNum;
    private String city;
    private String state;
    private String zipcode;
    private String country;
    private String addrsType;
	public Long getOrderId() {
		return orderId;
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
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getPhno() {
		return phno;
	}
	public void setPhno(Long phno) {
		this.phno = phno;
	}
	public Set<String> getRoles() {
		return roles;
	}
	public void setRoles(Set<String> roles) {
		this.roles = roles;
	}
	public Integer getAddrsId() {
		return addrsId;
	}
	public void setAddrsId(Integer addrsId) {
		this.addrsId = addrsId;
	}
	public String getHouseNum() {
		return houseNum;
	}
	public void setHouseNum(String houseNum) {
		this.houseNum = houseNum;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getZipcode() {
		return zipcode;
	}
	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getAddrsType() {
		return addrsType;
	}
	public void setAddrsType(String addrsType) {
		this.addrsType = addrsType;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	@Override
	public String toString() {
		return "OrderResponseDto [orderId=" + orderId + ", orderTrackingnum=" + orderTrackingnum + ", totalQuantity="
				+ totalQuantity + ", totalPrice=" + totalPrice + ", deliveryDate=" + deliveryDate + ", razorpayOrderid="
				+ razorpayOrderid + ", razorpayPaymentId=" + razorpayPaymentId + ", createDate=" + createDate
				+ ", updateDate=" + updateDate + ", userId=" + userId + ", userName=" + userName + ", email=" + email
				+ ", phno=" + phno + ", roles=" + roles + ", addrsId=" + addrsId + ", houseNum=" + houseNum + ", city="
				+ city + ", state=" + state + ", zipcode=" + zipcode + ", country=" + country + ", addrsType="
				+ addrsType + "]";
	}
	public OrderResponseDto(Long orderId, String orderTrackingnum, Integer totalQuantity, BigDecimal totalPrice,
			LocalDateTime deliveryDate, String razorpayOrderid, String razorpayPaymentId, LocalDateTime createDate,
			LocalDateTime updateDate, Long userId, String userName, String email, Long phno, Set<String> roles,
			Integer addrsId, String houseNum, String city, String state, String zipcode, String country,
			String addrsType) {
		super();
		this.orderId = orderId;
		this.orderTrackingnum = orderTrackingnum;
		this.totalQuantity = totalQuantity;
		this.totalPrice = totalPrice;
		this.deliveryDate = deliveryDate;
		this.razorpayOrderid = razorpayOrderid;
		this.razorpayPaymentId = razorpayPaymentId;
		this.createDate = createDate;
		this.updateDate = updateDate;
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		this.phno = phno;
		this.roles = roles;
		this.addrsId = addrsId;
		this.houseNum = houseNum;
		this.city = city;
		this.state = state;
		this.zipcode = zipcode;
		this.country = country;
		this.addrsType = addrsType;
	}
	public OrderResponseDto() {
		super();
	}
	
    
}
