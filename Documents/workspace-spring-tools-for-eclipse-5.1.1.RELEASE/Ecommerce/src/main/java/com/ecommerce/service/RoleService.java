package com.ecommerce.service;

import java.util.List;

import com.ecommerce.entity.RoleEntity;
import com.ecommerce.model.RoleDto;
import com.ecommerce.model.RoleResponse;

public interface RoleService {
public RoleEntity createeRole(RoleDto roledto);
public List<RoleResponse>getAllRoles();
public RoleResponse getRoleById(Integer roleId);
public RoleResponse getRoleByName(String roleName);
public RoleDto updateRole(Integer roleId,RoleDto roleDto);
}
