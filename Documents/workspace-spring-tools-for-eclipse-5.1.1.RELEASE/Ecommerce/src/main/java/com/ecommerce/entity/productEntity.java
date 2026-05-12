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
@Table(name="PRODUCT")
public class productEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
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
@CreationTimestamp
private LocalDateTime dateCreated;
@UpdateTimestamp
private LocalDateTime lastUpdated;
@ManyToOne
@JoinColumn(name="category_id",referencedColumnName="categoryid")
private ProductCategoryEntity category;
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
public ProductCategoryEntity getCategory() {
	return category;
}
public void setCategory(ProductCategoryEntity category) {
	this.category = category;
}
@Override
public String toString() {
	return "productEntity [productId=" + productId + ", name=" + name + ", description=" + description + ", title="
			+ title + ", unitprice=" + unitprice + ", imageUrl=" + imageUrl + ", active=" + active + ", unitsStock="
			+ unitsStock + ", createdBy=" + createdBy + ", updateBy=" + updateBy + ", dateCreated=" + dateCreated
			+ ", lastUpdated=" + lastUpdated + ", category=" + category + "]";
}
public productEntity(Integer productId, String name, String description, String title, BigDecimal unitprice,
		String imageUrl, Boolean active, Integer unitsStock, Integer createdBy, Integer updateBy,
		LocalDateTime dateCreated, LocalDateTime lastUpdated, ProductCategoryEntity category) {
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
	this.category = category;
}
public productEntity() {
	super();
}

}
