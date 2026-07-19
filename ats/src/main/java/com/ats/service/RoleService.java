package com.ats.service;

import com.ats.entity.Role;

public interface RoleService {
	
	Role insertRole(Role role);
	
	Role getRoleById(Integer role);
	
	String deleteById(Integer id);
	
	String update(Role role);

}
