package com.ecommerce.model;

import java.time.LocalDate;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.ecommerce.entity.RoleEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

public class UserDto {
	private String name;
	private String email;
	private String pwd;
	private Long phno;
	private String pwdUpdate;
	private Set<String> roleNames;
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
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	public Long getPhno() {
		return phno;
	}
	public void setPhno(Long phno) {
		this.phno = phno;
	}
	public String getPwdUpdate() {
		return pwdUpdate;
	}
	public void setPwdUpdate(String pwdUpdate) {
		this.pwdUpdate = pwdUpdate;
	}
	public Set<String> getRoleNames() {
		return roleNames;
	}
	public void setRoleNames(Set<String> roleNames) {
		this.roleNames = roleNames;
	}
	@Override
	public String toString() {
		return "UserDto [name=" + name + ", email=" + email + ", pwd=" + pwd + ", phno=" + phno + ", pwdUpdate="
				+ pwdUpdate + ", roleNames=" + roleNames + "]";
	}
	public UserDto(String name, String email, String pwd, Long phno, String pwdUpdate, Set<String> roleNames) {
		super();
		this.name = name;
		this.email = email;
		this.pwd = pwd;
		this.phno = phno;
		this.pwdUpdate = pwdUpdate;
		this.roleNames = roleNames;
	}
	public UserDto() {
		super();
	}
	
}
