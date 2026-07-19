package com.ats.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ats.entity.Role;
import com.ats.exception.RoleNotFoundException;
import com.ats.repository.RoleRepository;
import com.ats.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {

	@Autowired
	RoleRepository roleRepository;

	@Override
	public Role insertRole(Role role) {
		return roleRepository.save(role);

	}

	@Override
	public Role getRoleById(Integer id) {
		return roleRepository.findById(id).orElseThrow(() -> new RoleNotFoundException("Role not found" + id));
	}

	@Override
	public String deleteById(Integer id) {
		if (!roleRepository.existsById(id)) {
			throw new RoleNotFoundException("RoleNot found");
		}
		roleRepository.deleteById(id);
		return "succesfully delated";

	}

	@Override
	public String update(Role role) {
		
		Role existingrole=roleRepository.findById(role.getRoleId()).orElseThrow(()->new RoleNotFoundException("Role not found"+role.getRoleId() ));
		if(existingrole.getRoleId()==1) {
			existingrole.setRoleName(role.getRoleName());
			existingrole.setStatus(role.getStatus());
			existingrole.setCreatedBy(role.getCreatedBy());
			existingrole.setCreatedDate(role.getCreatedDate());
			existingrole.setRoleDescription(role.getRoleDescription());
			
		
		 roleRepository.save(existingrole);
		}
		return "Role Details Update Successfully";
	}
	
	
}
