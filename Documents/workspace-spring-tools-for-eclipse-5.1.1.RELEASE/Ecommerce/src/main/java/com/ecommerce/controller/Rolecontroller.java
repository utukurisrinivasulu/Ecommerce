package com.ecommerce.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.RoleEntity;
import com.ecommerce.model.ResponseMessage;
import com.ecommerce.model.RoleDto;
import com.ecommerce.model.RoleResponse;
import com.ecommerce.service.RoleService;
import com.ecommerce.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="RoleRestController",description="Register,read,upate")
public class Rolecontroller {
	private static final Logger log=LoggerFactory.getLogger(Rolecontroller.class);	
			@Autowired
private RoleService service;	
	@PostMapping("/create")
	@Operation(summary="Creating roles",description="Creating new role")
	@ApiResponses({
		@ApiResponse(responseCode="200",description="Roles created successfully"),
		@ApiResponse(responseCode = "400", description = "Invalid input (Role name is missing)"),
	    @ApiResponse(responseCode = "409", description = "Role already exists"),
	    @ApiResponse(responseCode = "500", description = "Internal server error")
	})
public ResponseEntity<ResponseMessage>createcontroller(@RequestBody RoleDto dto)
{
		log.info("Create Role API called wth request: {}",dto);
	RoleEntity createeRole = service.createeRole(dto);
	log.info("Role created successfully with id :{}",createeRole.getRoleId());
	return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCESS,"Creation role is success",createeRole));
	}
	@GetMapping("/selectAll")
	@Operation(summary="Get all roles",description="Fetch all roles from the System")
	@ApiResponses({
		@ApiResponse(responseCode="200",description="Roles fetched successfully"),
		@ApiResponse(responseCode="404",description="No roles found")
	})
	public ResponseEntity<ResponseMessage>giveAllroles()
	{
		log.info("Get All Roles API called");
		List<RoleResponse> allRoles = service.getAllRoles();
		log.info("Fetched {} roles from database",allRoles.size());
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Roles fetched success",allRoles));
	}
	@GetMapping("/getbyid")
	@Operation(summary="get role by id",description="Fetch role details using role id")
	@ApiResponses({
	@ApiResponse(responseCode="200",description="Role fetched successfully"),
	@ApiResponse(responseCode="404",description="role not found")
	})
	public ResponseEntity<ResponseMessage>giveRoleByid(@RequestParam Integer id)
	{
		log.info("Get role by id api called with id:{}",id);
		RoleResponse roleById = service.getRoleById(id);
		log.info("Role fetched successfully for  id:{}",id);
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Role fetched successfully",roleById));
		
	}
	@GetMapping("/getbyname")
	@Operation(summary="Get role by name",description="Fetch role details using role name ")
	@ApiResponses({
		@ApiResponse(responseCode="200",description="Role is fetched successfully"),
		@ApiResponse(responseCode="404",description="Role not found")
	})
	public ResponseEntity<ResponseMessage>giveroleByName(@RequestParam String roleName)
	{
		log.info("Get Role by name api called with rolename:{}",roleName);
		RoleResponse roleByName = service.getRoleByName(roleName);
		log.info("Role fetched successfully for role name:{}",roleName);
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Role fetched successfully",roleByName));
		
	}
	@PutMapping("/update")
	 @Operation(summary = "Update role", description = "Update role details using role ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Role updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input"),
        @ApiResponse(responseCode = "404", description = "Role not found")
    })
	public ResponseEntity<ResponseMessage>giveroleByName(@RequestParam Integer id,@RequestBody RoleDto dto)
	{
		log.info("Upadate role api called for id:{} with data:{}",id,dto);
		  RoleDto updateRole = service.updateRole(id,dto);
		  log.info("Role updated successfully for id:{}",id);
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Role fetched successfully",updateRole));
		
	}
}
