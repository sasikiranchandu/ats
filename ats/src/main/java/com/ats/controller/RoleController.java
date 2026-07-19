package com.ats.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ats.entity.Role;
import com.ats.service.RoleService;

@RestController
@RequestMapping("/api/ats")
public class RoleController {

	@Autowired
	RoleService roleService;

	@PostMapping("inserRole")
	Role insertRole(@RequestBody Role role) {
		return roleService.insertRole(role);
	}

	@DeleteMapping("/deletebyid/{id}")
	String deleteByRole(@PathVariable int id) {
		roleService.deleteById(id);
		return "successfully deleted";
	}

	@GetMapping("/getidby/{id}")
	Role getRoleById(@PathVariable Integer id) {
		return roleService.getRoleById(id);
	}
	
	
	@PutMapping("update")
	String updateRole(@RequestBody Role role) {
		roleService.update(role);
		return "update sucessfully";
	}
	

}
