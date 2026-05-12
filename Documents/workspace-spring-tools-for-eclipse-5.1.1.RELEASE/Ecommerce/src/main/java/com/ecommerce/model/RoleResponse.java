package com.ecommerce.model;

public class RoleResponse {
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
		return "RoleResponse [roleId=" + roleId + ", name=" + name + "]";
	}
	public RoleResponse(Integer roleId, String name) {
		super();
		this.roleId = roleId;
		this.name = name;
	}
	public RoleResponse() {
		super();
	}
	

}
