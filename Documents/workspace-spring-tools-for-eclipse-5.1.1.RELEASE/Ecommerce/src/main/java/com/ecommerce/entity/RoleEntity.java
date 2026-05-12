package com.ecommerce.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="ROLES_DTLS")
public class RoleEntity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer roleId;
private String name;
public Integer getRoleId() {
	return roleId;
}
public void setRoleId(Integer roleId) {
	this.roleId = roleId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
@Override
public String toString() {
	return "RoleEntity [roleId=" + roleId + ", name=" + name + "]";
}
public RoleEntity(Integer roleId, String name) {
	super();
	this.roleId = roleId;
	this.name = name;
}
public RoleEntity() {
	super();
}

}
