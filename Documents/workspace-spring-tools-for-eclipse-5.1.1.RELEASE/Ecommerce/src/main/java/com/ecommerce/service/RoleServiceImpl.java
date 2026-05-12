package com.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.RoleEntity;
import com.ecommerce.exception.NoDataIsPresent;
import com.ecommerce.exception.RoleAlreadyExists;
import com.ecommerce.exception.RoleAndNameRequired;
import com.ecommerce.model.RoleDto;
import com.ecommerce.model.RoleResponse;
import com.ecommerce.repo.RoleRepository;
@Service
public class RoleServiceImpl implements RoleService{
	private static final Logger log=LoggerFactory.getLogger(RoleServiceImpl.class);
	@Autowired
	private RoleRepository repo;
RoleEntity entity=null;
	@Override
	public RoleEntity createeRole(RoleDto roledto) {
		log.info("Creating role with request:{}",roledto);
		if(roledto==null || roledto.getName()==null||roledto.getName().isEmpty())
		{
			log.warn("Role creation failed due to rolename is missing");
			throw new RoleAndNameRequired("Roles and rolesname is required");
		}
		if(repo.existsByName(roledto.getName()))
		{
			log.warn("Role already exists with name:{}",roledto.getName());
			throw new RoleAlreadyExists("Role alreaddy exists:"+roledto.getName());
		}
		 entity=new RoleEntity();
		entity.setName(roledto.getName());
		RoleEntity save = repo.save(entity);
		log.info("Role created successfully with Id:{}",save.getRoleId());
		return save;
	}
	@Override
	public List<RoleResponse> getAllRoles() {
		log.info("Fetching all roles form the database");
		List<RoleEntity> all = repo.findAll();
		if(all.isEmpty())
		{
			log.warn("No roles found in database");
			throw new NoDataIsPresent("No data is present in it");
		}
		List<RoleResponse>dtos=new ArrayList<>();
		for(RoleEntity entity:all)
		{
			RoleResponse dto=new RoleResponse();
			dto.setName(entity.getName());
			dto.setRoleId(entity.getRoleId());
			dtos.add(dto);
		}
		log.info("Sucessfully fetched{} roles",dtos.size());
		return dtos;
	}
	@Override
	public RoleResponse getRoleById(Integer roleId) {
		log.info("Fetching role by Id:{}",roleId);
		if(roleId==null || roleId<=0)
		{
			log.warn("Invalid role Id Provided:{}",roleId);
			throw new IllegalArgumentException("Invalid roleId");
		}
		Optional<RoleEntity> byId = repo.findById(roleId);
		if(byId.isPresent())
		{
			RoleResponse response=new RoleResponse();
			RoleEntity roleEntity = byId.get();
			response.setRoleId(roleEntity.getRoleId());
			response.setName(roleEntity.getName());
			log.info("Role found for id:{}",roleId);
			return response;
			
		}else
		{
			log.warn("Role not found for Id:{}",roleId);
			throw new IllegalArgumentException("Id is not found");
		}
		
	}
	@Override
	public RoleResponse getRoleByName(String roleName) {
		log.info("Fetching role by name:{}",roleName);
		if(roleName==null || roleName.isEmpty())
		{
			log.warn("Role name is empty");
			throw new IllegalArgumentException("role name could not be empty");
		}
		RoleEntity byName = repo.findByName(roleName);
		if(byName==null)
		{
			log.warn("Role not found with name:{}",roleName);
			throw new IllegalArgumentException("roles not found");
		}
		
		RoleResponse dto=new RoleResponse();
		dto.setRoleId(byName.getRoleId());
		dto.setName(byName.getName());
		log.info("Role found with name:{}",roleName);
		
		return dto;
	}
	@Override
	public RoleDto updateRole(Integer roleId, RoleDto roleDto) {
		log.info("Updating role with id:{} and data:{}",roleId,roleDto);
		if(roleId==null||roleId<=0)
		{
			log.warn("invalid role Id:{}",roleId);
			throw new IllegalArgumentException("Invalid roleId");
		}
		if(roleDto==null||roleDto.getName()==null||roleDto.getName().isEmpty())
		{
			log.warn("Role name is empty for update");
			throw new IllegalArgumentException("Role name cannot be empty");
		}
		Optional<RoleEntity> byId = repo.findById(roleId);
		if(byId.isPresent())
		{
			RoleEntity roleEntity = byId.get();
			if(repo.existsByName(roleDto.getName())&& !roleEntity.getName().equalsIgnoreCase(roleDto.getName()))
			{
				log.warn("Duplicate role and name is attempted",roleDto.getName());
				throw new IllegalArgumentException("Role name already exists");
			}
			roleEntity.setName(roleDto.getName());
			RoleEntity save = repo.save(roleEntity);
			RoleDto dto=new RoleDto();
			dto.setName(save.getName());
			log.info("Role updated sucessfully for id:{}",roleId);
			return dto;
		}
		
		else
		{
			log.warn("Role not found for update with ID: {}", roleId);
			throw new IllegalArgumentException("Role not found with id::"+roleDto);
		}
	}
}
