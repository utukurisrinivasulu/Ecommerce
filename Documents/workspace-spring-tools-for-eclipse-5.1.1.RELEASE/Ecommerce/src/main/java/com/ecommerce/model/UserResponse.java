package com.ecommerce.model;

import java.time.LocalDate;
import java.util.Set;

public class UserResponse {
	private Integer userid;
	private String name;
	private String email;
	private Long phno;
	private LocalDate createDate;
	private LocalDate updateDate;
	private Set<RoleResponse>roles;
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
	public LocalDate getCreateDate() {
		return createDate;
	}
	public void setCreateDate(LocalDate createDate) {
		this.createDate = createDate;
	}
	public LocalDate getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(LocalDate updateDate) {
		this.updateDate = updateDate;
	}
	public Set<RoleResponse> getRoles() {
		return roles;
	}
	public void setRoles(Set<RoleResponse> roles) {
		this.roles = roles;
	}
	@Override
	public String toString() {
		return "UserResponse [userid=" + userid + ", name=" + name + ", email=" + email + ", phno=" + phno
				+ ", createDate=" + createDate + ", updateDate=" + updateDate + ", roles=" + roles + "]";
	}
	public UserResponse(Integer userid, String name, String email, Long phno, LocalDate createDate,
			LocalDate updateDate, Set<RoleResponse> roles) {
		super();
		this.userid = userid;
		this.name = name;
		this.email = email;
		this.phno = phno;
		this.createDate = createDate;
		this.updateDate = updateDate;
		this.roles = roles;
	}
	public UserResponse() {
		super();
	}

}
