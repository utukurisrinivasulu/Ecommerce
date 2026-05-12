package com.ecommerce.model;

import com.ecommerce.entity.UserEntity;

public class ShippingResponseDto {
	private Integer addrsId;
	private String houseNum;
	private String city;
	private String state;
	private String zipcode;
	private String country;
	private String addrsType;
	private Integer userId;
	private String userName;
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
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	@Override
	public String toString() {
		return "ShippingResponseDto [addrsId=" + addrsId + ", houseNum=" + houseNum + ", city=" + city + ", state="
				+ state + ", zipcode=" + zipcode + ", country=" + country + ", addrsType=" + addrsType + ", userId="
				+ userId + ", userName=" + userName + "]";
	}
	public ShippingResponseDto(Integer addrsId, String houseNum, String city, String state, String zipcode,
			String country, String addrsType, Integer userId, String userName) {
		super();
		this.addrsId = addrsId;
		this.houseNum = houseNum;
		this.city = city;
		this.state = state;
		this.zipcode = zipcode;
		this.country = country;
		this.addrsType = addrsType;
		this.userId = userId;
		this.userName = userName;
	}
	public ShippingResponseDto() {
		super();
	}
	
}
