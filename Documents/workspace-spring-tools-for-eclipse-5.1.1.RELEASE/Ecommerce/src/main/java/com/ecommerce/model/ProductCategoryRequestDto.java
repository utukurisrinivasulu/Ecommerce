package com.ecommerce.model;

public class ProductCategoryRequestDto {
private String categoryDescription;
private String activesw;
private Integer createdBy;
private Integer updatedBy;
public String getCategoryDescription() {
	return categoryDescription;
}
public void setCategoryDescription(String categoryDescription) {
	this.categoryDescription = categoryDescription;
}
public String getActivesw() {
	return activesw;
}
public void setActivesw(String activesw) {
	this.activesw = activesw;
}
public Integer getCreatedBy() {
	return createdBy;
}
public void setCreatedBy(Integer createdBy) {
	this.createdBy = createdBy;
}
public Integer getUpdatedBy() {
	return updatedBy;
}
public void setUpdatedBy(Integer updatedBy) {
	this.updatedBy = updatedBy;
}
@Override
public String toString() {
	return "ProductCategoryRequestDto [categoryDescription=" + categoryDescription + ", activesw=" + activesw
			+ ", createdBy=" + createdBy + ", updatedBy=" + updatedBy + "]";
}
public ProductCategoryRequestDto(String categoryDescription, String activesw, Integer createdBy, Integer updatedBy) {
	super();
	this.categoryDescription = categoryDescription;
	this.activesw = activesw;
	this.createdBy = createdBy;
	this.updatedBy = updatedBy;
}
public ProductCategoryRequestDto() {
	super();
}

}
