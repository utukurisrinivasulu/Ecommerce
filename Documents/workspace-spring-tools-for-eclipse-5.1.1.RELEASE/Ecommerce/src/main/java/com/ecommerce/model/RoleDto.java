package com.ecommerce.model;

public class RoleDto {
	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "RoleDto [name=" + name + "]";
	}

	public RoleDto(String name) {
		super();
		this.name = name;
	}

	public RoleDto() {
		super();
	}
	

}
