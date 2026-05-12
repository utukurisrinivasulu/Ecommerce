package com.ecommerce.model;

public class ShippingAddressDto {
	
	private String houseNum;
	private String city;
	private String state;
	private String zipcode;
	private String country;
	private String addrsType;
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
	@Override
	public String toString() {
		return "ShippingAddressDto [houseNum=" + houseNum + ", city=" + city + ", state=" + state + ", zipcode="
				+ zipcode + ", country=" + country + ", addrsType=" + addrsType + "]";
	}
	public ShippingAddressDto() {
		super();
	}
	
}
