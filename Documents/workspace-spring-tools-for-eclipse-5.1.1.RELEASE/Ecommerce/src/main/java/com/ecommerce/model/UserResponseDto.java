package com.ecommerce.model;

import java.time.LocalDate;
import java.util.Set;

public class UserResponseDto {
private Integer userid;
private String name;
private String email;
private Long phno;
private LocalDate createdDate;
private LocalDate updatedDate;
private Set<String> roles;
public Integer getUserid() {
	return userid;
}
public void setUserid(Integer userid) {
	this.userid = userid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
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
public LocalDate getCreatedDate() {
	return createdDate;
}
public void setCreatedDate(LocalDate createdDate) {
	this.createdDate = createdDate;
}
public LocalDate getUpdatedDate() {
	return updatedDate;
}
public void setUpdatedDate(LocalDate updatedDate) {
	this.updatedDate = updatedDate;
}
public Set<String> getRoles() {
	return roles;
}
public void setRoles(Set<String> roles) {
	this.roles = roles;
}
@Override
public String toString() {
	return "UserResponseDto [userid=" + userid + ", name=" + name + ", email=" + email + ", phno=" + phno
			+ ", createdDate=" + createdDate + ", updatedDate=" + updatedDate + ", roles=" + roles + "]";
}
public UserResponseDto(Integer userid, String name, String email, Long phno, LocalDate createdDate,
		LocalDate updatedDate, Set<String> roles) {
	super();
	this.userid = userid;
	this.name = name;
	this.email = email;
	this.phno = phno;
	this.createdDate = createdDate;
	this.updatedDate = updatedDate;
	this.roles = roles;
}
public UserResponseDto() {
	super();
}



}
