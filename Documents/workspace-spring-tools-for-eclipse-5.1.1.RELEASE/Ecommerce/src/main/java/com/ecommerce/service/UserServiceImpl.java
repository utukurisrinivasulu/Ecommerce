package com.ecommerce.service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.RoleEntity;
import com.ecommerce.entity.ShippingAddressEntity;
import com.ecommerce.entity.UserEntity;
import com.ecommerce.model.LoginRequestDto;
import com.ecommerce.model.ResetPwdDto;
import com.ecommerce.model.RoleResponse;
import com.ecommerce.model.ShippingAddressDto;
import com.ecommerce.model.ShippingResponseDto;
import com.ecommerce.model.UserDto;
import com.ecommerce.model.UserResponse;
import com.ecommerce.model.UserResponseDto;
import com.ecommerce.repo.RoleRepository;
import com.ecommerce.repo.ShippingAddressRepository;
import com.ecommerce.repo.UserRepository;
@Service
public class UserServiceImpl implements UserService {
	@Autowired
private UserRepository userRepository;
	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private ShippingAddressRepository addressrepo;
	@Override
	public UserResponseDto saveUser(UserDto userDto) {
		if(userDto==null ||userDto.getEmail()==null||userDto.getEmail().isEmpty()||userDto.getName()==null||userDto.getName().isEmpty())
		{
			throw new IllegalArgumentException("Email and name must be requeired");
		}
		if(userRepository.existsByEmail(userDto.getEmail()))
		{
			throw new RuntimeException("User already exists with email:"+userDto.getEmail());
		}
		UserEntity entity=new UserEntity();
		entity.setName(userDto.getName());
		entity.setEmail(userDto.getEmail());
		entity.setPwd(userDto.getPwd());
		entity.setPhno(userDto.getPhno());
		entity.setPwdUpdate("NO");
		Set<RoleEntity>roleset=new HashSet<>();
		if (userDto.getRoleNames()!= null && !userDto.getRoleNames().isEmpty()) {
			for(String roleName:userDto.getRoleNames())
			{
				RoleEntity role = roleRepository.findByName(roleName);
				if(role==null)
				{
					throw new IllegalArgumentException("Role not found:" +roleName);
				}
				roleset.add(role);
			}
			
		    
		}
		else
		{
			throw new IllegalArgumentException("Atleast one role is required");
		}
		entity.setRoles(roleset);
		UserEntity save = userRepository.save(entity);
		UserResponseDto response=new UserResponseDto();
		response.setUserid(save.getUserId());
		response.setName(save.getName());
		response.setEmail(save.getEmail());
		response.setPhno(save.getPhno());
		response.setCreatedDate(save.getCreatedDate());
		response.setUpdatedDate(save.getUpdatedDate());
		Set<String>roleNames=new HashSet<>();
		for(RoleEntity r:save.getRoles())
		{
			roleNames.add(r.getName());
		}
		response.setRoles(roleNames);
		return response;
		
	}	
	@Override
	public UserResponse login(LoginRequestDto loginDto)
	{
		if(loginDto==null || loginDto.getEmail()==null || loginDto.getEmail().isBlank()|| loginDto.getPwd()==null || loginDto.getPwd().isEmpty())
		{
			throw new IllegalArgumentException("Email is required");
		}
		UserEntity user = userRepository.findByEmail(loginDto.getEmail());
		if(user==null)
		{
			throw new IllegalArgumentException(" user not found with email");
		}
		if(!user.getPwd().equals(loginDto.getEmail()))
		{
			throw new IllegalArgumentException("Invalid password");
		}
		UserResponse response=new UserResponse();
		response.setUserid(user.getUserId());
		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setPhno(user.getPhno());
		response.setCreateDate(user.getCreatedDate());
		response.setUpdateDate(user.getUpdatedDate());
		Set<RoleResponse>roleDtos=new HashSet<>();
		if(user.getRoles()!=null && !user.getRoles().isEmpty())
		{
			for(RoleEntity use:user.getRoles())
			{
				RoleResponse rto=new RoleResponse();
				rto.setRoleId(user.getUserId());
				rto.setName(use.getName());
				roleDtos.add(rto);
			}
		}
		response.setRoles(roleDtos);
		return response;
	}
	@Override
	public ResetPwdDto resetPassword(ResetPwdDto resetPwdDto)
	{
		if(resetPwdDto==null||resetPwdDto.getEmail()==null || resetPwdDto.getEmail().isEmpty()||resetPwdDto.getConfirmPwd()==null||resetPwdDto.getConfirmPwd().isEmpty()||resetPwdDto.getNewPwd()==null||resetPwdDto.getNewPwd().isEmpty())
		{
			throw new IllegalArgumentException("mail and password is required");
		}
		if(!resetPwdDto.getConfirmPwd().equals( resetPwdDto.getNewPwd()) )
		{
			throw new IllegalArgumentException("new password and confirm password not match");
		}
		UserEntity userEntity = userRepository.findByEmail(resetPwdDto.getEmail());
		if(userEntity!=null)
		{
			userEntity.setPwd(resetPwdDto.getNewPwd());
			userEntity.setPwdUpdate("yes");
			UserEntity save = userRepository.save(userEntity);
			ResetPwdDto response=new ResetPwdDto();
			response.setEmail(userEntity.getEmail());
			response.setNewPwd(userEntity.getPwd());
			response.setConfirmPwd(userEntity.getPwdUpdate());
			return response;
		}
		throw new IllegalArgumentException("use is not found");
		
		
	}
	public UserResponseDto getUserByEmail(String email)
	{
		if(email==null||email.isEmpty())
		{
			throw new IllegalArgumentException("Email is required");
		}
		UserEntity byEmail = userRepository.findByEmail(email);
		if(byEmail==null)
		{
			throw new IllegalArgumentException("User not found with email::"+email);
		}
		UserResponseDto response=new UserResponseDto();
		response.setUserid(byEmail.getUserId());
		response.setName(byEmail.getName());
		response.setEmail(byEmail.getEmail());
		response.setPhno(byEmail.getPhno());
		response.setCreatedDate(byEmail.getCreatedDate());
		response.setUpdatedDate(byEmail.getUpdatedDate());
		Set<String>roles=new HashSet<>();
		if(byEmail.getRoles()!=null && !byEmail.getRoles().isEmpty())
		{
			for(RoleEntity role:byEmail.getRoles())
			{
				roles.add(role.getName());
			}
		}
		response.setRoles(roles);
		return response;
	}
	@Override
	public ShippingResponseDto saveAddress(Integer userId,ShippingAddressDto dto)
	{
		 if (userId == null || dto == null
		            || dto.getCity() == null || dto.getCity().isEmpty()
		            || dto.getState() == null || dto.getState().isEmpty()
		            || dto.getZipcode() == null || dto.getZipcode().isEmpty()) {

		        throw new IllegalArgumentException("All address fields are required");
		    }
		 Optional<UserEntity> byId = userRepository.findById(userId);
		 if(!byId.isPresent())
		 {
			 throw new IllegalArgumentException("User not with id:"+userId);
		 }
		 UserEntity userEntity = byId.get();
		 ShippingAddressEntity entity=new ShippingAddressEntity();
		 entity.setHouseNum(dto.getHouseNum());
		 entity.setCity(dto.getCity());
		 entity.setState(dto.getState());
		 entity.setZipcode(dto.getZipcode());
		 entity.setCountry(dto.getCountry());
		 entity.setAddrsType(dto.getAddrsType());
		 entity.setUser(userEntity);
		 ShippingAddressEntity save = addressrepo.save(entity);
		 ShippingResponseDto res=new ShippingResponseDto();
		 res.setAddrsId(save.getAddrsId());
		 res.setHouseNum(save.getHouseNum());
		 res.setCity(save.getCity());
		 res.setState(save.getState());
	        res.setZipcode(save.getZipcode());
	        res.setCountry(save.getCountry());
	        res.setAddrsType(save.getAddrsType());
	       res.setUserId(userEntity.getUserId());
	       res.setUserName(userEntity.getName());
	       

	        return res;
		 
	}
	@Override
	public ShippingResponseDto deleteShippingAddress(Integer shippingAddressId) {

	    if (shippingAddressId == null) {
	        throw new IllegalArgumentException("Address ID is required");
	    }

	    Optional<ShippingAddressEntity> optional = addressrepo.findById(shippingAddressId);

	    if (!optional.isPresent()) {
	        throw new IllegalArgumentException("Address not found with id: " + shippingAddressId);
	    }

	    ShippingAddressEntity entity = optional.get();

	    // ✅ Delete
	    addressrepo.delete(entity);

	    // ✅ Entity → Response DTO (manual mapping)
	    ShippingResponseDto response = new ShippingResponseDto();

	    response.setAddrsId(entity.getAddrsId());
	    response.setHouseNum(entity.getHouseNum());
	    response.setCity(entity.getCity());
	    response.setState(entity.getState());
	    response.setZipcode(entity.getZipcode());
	    response.setCountry(entity.getCountry());
	    response.setAddrsType(entity.getAddrsType());

	    // 🔥 Many-to-One mapping
	    if (entity.getUser() != null) {
	        response.setUserId(entity.getUser().getUserId());
	        response.setUserName(entity.getUser().getName());
	    }

	    return response;
	}
	
}
