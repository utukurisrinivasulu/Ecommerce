package com.ecommerce.entity;

import java.time.LocalDate;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="User_Dtls")
public class UserEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer userId;
	private String name;
	private String email;
	private String pwd;
	private Long phno;
	private String pwdUpdate;
	@CreationTimestamp
	private LocalDate createdDate;
	@UpdateTimestamp
	private LocalDate updatedDate;
	@ManyToMany(fetch=FetchType.EAGER)
	@JoinTable(name="USER_ROLES",
	joinColumns=@JoinColumn(name="USER_ID",referencedColumnName="userId"),inverseJoinColumns=@JoinColumn(name="ROLE_ID",referencedColumnName="roleId"))
	private Set<RoleEntity>roles;
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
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
	public Set<RoleEntity> getRoles() {
		return roles;
	}
	public void setRoles(Set<RoleEntity> roles) {
		this.roles = roles;
	}
	@Override
	public String toString() {
		return "UserEntity [userId=" + userId + ", name=" + name + ", email=" + email + ", pwd=" + pwd + ", phno="
				+ phno + ", pwdUpdate=" + pwdUpdate + ", createdDate=" + createdDate + ", updatedDate=" + updatedDate
				+ ", roles=" + roles + "]";
	}
	public UserEntity(String name, String email, String pwd, Long phno, String pwdUpdate, LocalDate createdDate,
			LocalDate updatedDate, Set<RoleEntity> roles) {
		super();
		this.name = name;
		this.email = email;
		this.pwd = pwd;
		this.phno = phno;
		this.pwdUpdate = pwdUpdate;
		this.createdDate = createdDate;
		this.updatedDate = updatedDate;
		this.roles = roles;
	}
	public UserEntity() {
		super();
	}
	

}
