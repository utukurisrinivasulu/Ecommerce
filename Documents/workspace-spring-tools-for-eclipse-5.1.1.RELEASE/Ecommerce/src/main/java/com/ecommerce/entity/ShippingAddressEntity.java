package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="SHIPPING_ADDRESS")
public class ShippingAddressEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer addrsId;
private String houseNum;
private String city;
private String state;
private String zipcode;
private String country;
private String addrsType;
@ManyToOne
@JoinColumn(name="user_id",referencedColumnName="userId")
private UserEntity user;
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
public UserEntity getUser() {
	return user;
}
public void setUser(UserEntity user) {
	this.user = user;
}
@Override
public String toString() {
	return "ShippingAddressEntity [addrsId=" + addrsId + ", houseNum=" + houseNum + ", city=" + city + ", state="
			+ state + ", zipcode=" + zipcode + ", country=" + country + ", addrsType=" + addrsType + ", user=" + user
			+ "]";
}
public ShippingAddressEntity(String houseNum, String city, String state, String zipcode, String country,
		String addrsType, UserEntity user) {
	super();
	this.houseNum = houseNum;
	this.city = city;
	this.state = state;
	this.zipcode = zipcode;
	this.country = country;
	this.addrsType = addrsType;
	this.user = user;
}
public ShippingAddressEntity() {
	super();
}
}
