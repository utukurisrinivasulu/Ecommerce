package com.ecommerce.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductResponseDto {
	private Integer productId;
    private String name;
    private String description;
    private String title;
    private BigDecimal unitprice;
    private String imageUrl;
    private Boolean active;
    private Integer unitsStock;
    private Integer createdBy;
    private Integer updateBy;
    private LocalDateTime dateCreated;
    private LocalDateTime lastUpdated;

    // full object
    private Integer categoryId;
    private String categoryName;
	public Integer getProductId() {
		return productId;
	}
	public void setProductId(Integer productId) {
		this.productId = productId;
	}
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
	public BigDecimal getUnitprice() {
		return unitprice;
	}
	public void setUnitprice(BigDecimal unitprice) {
		this.unitprice = unitprice;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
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
	public LocalDateTime getDateCreated() {
		return dateCreated;
	}
	public void setDateCreated(LocalDateTime dateCreated) {
		this.dateCreated = dateCreated;
	}
	public LocalDateTime getLastUpdated() {
		return lastUpdated;
	}
	public void setLastUpdated(LocalDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}
	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	@Override
	public String toString() {
		return "ProductResponseDto [productId=" + productId + ", name=" + name + ", description=" + description
				+ ", title=" + title + ", unitprice=" + unitprice + ", imageUrl=" + imageUrl + ", active=" + active
				+ ", unitsStock=" + unitsStock + ", createdBy=" + createdBy + ", updateBy=" + updateBy
				+ ", dateCreated=" + dateCreated + ", lastUpdated=" + lastUpdated + ", categoryId=" + categoryId
				+ ", categoryName=" + categoryName + "]";
	}
	public ProductResponseDto(Integer productId, String name, String description, String title, BigDecimal unitprice,
			String imageUrl, Boolean active, Integer unitsStock, Integer createdBy, Integer updateBy,
			LocalDateTime dateCreated, LocalDateTime lastUpdated, Integer categoryId, String categoryName) {
		super();
		this.productId = productId;
		this.name = name;
		this.description = description;
		this.title = title;
		this.unitprice = unitprice;
		this.imageUrl = imageUrl;
		this.active = active;
		this.unitsStock = unitsStock;
		this.createdBy = createdBy;
		this.updateBy = updateBy;
		this.dateCreated = dateCreated;
		this.lastUpdated = lastUpdated;
		this.categoryId = categoryId;
		this.categoryName = categoryName;
	}
	public ProductResponseDto() {
		super();
	}

	

}
