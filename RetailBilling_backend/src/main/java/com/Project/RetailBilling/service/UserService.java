package com.Project.RetailBilling.service;

import java.util.List;

import com.Project.RetailBilling.io.UserRequest;
import com.Project.RetailBilling.io.UserResponse;

public interface UserService {

	UserResponse createUser (UserRequest request);
	
	String getUserRole(String email);
	
	List<UserResponse> readUsers();
	
	void deleteuser(String id);
}
