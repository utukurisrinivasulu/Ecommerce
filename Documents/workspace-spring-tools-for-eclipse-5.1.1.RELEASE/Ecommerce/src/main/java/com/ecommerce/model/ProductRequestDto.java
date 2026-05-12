package com.ecommerce.model;

import java.math.BigDecimal;

public class ProductRequestDto {

    private String name;

    private String description;

    private String title;
    private String imageUrl;
    private BigDecimal unitprice;

    private Boolean active;

    private Integer unitsStock;

    private Integer createdBy;

    private Integer updateBy;

    // only category id from client
    private Integer categoryId;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public BigDecimal getUnitprice() {
		return unitprice;
	}

	public void setUnitprice(BigDecimal unitprice) {
		this.unitprice = unitprice;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Integer getUnitsStock() {
		return unitsStock;
	}

	public void setUnitsStock(Integer unitsStock) {
		this.unitsStock = unitsStock;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(Integer updateBy) {
		this.updateBy = updateBy;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	@Override
	public String toString() {
		return "ProductRequestDto [name=" + name + ", description=" + description + ", title=" + title + ", imageUrl="
				+ imageUrl + ", unitprice=" + unitprice + ", active=" + active + ", unitsStock=" + unitsStock
				+ ", createdBy=" + createdBy + ", updateBy=" + updateBy + ", categoryId=" + categoryId + "]";
	}

	public ProductRequestDto(String name, String description, String title, String imageUrl, BigDecimal unitprice,
			Boolean active, Integer unitsStock, Integer createdBy, Integer updateBy, Integer categoryId) {
		super();
		this.name = name;
		this.description = description;
		this.title = title;
		this.imageUrl = imageUrl;
		this.unitprice = unitprice;
		this.active = active;
		this.unitsStock = unitsStock;
		this.createdBy = createdBy;
		this.updateBy = updateBy;
		this.categoryId = categoryId;
	}

	public ProductRequestDto() {
		super();
	}

}