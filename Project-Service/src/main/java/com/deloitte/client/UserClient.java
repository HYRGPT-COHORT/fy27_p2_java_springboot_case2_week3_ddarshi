package com.deloitte.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.UserResponse;



@FeignClient(name = "User-Service")
public interface UserClient {
	 
	@GetMapping("/users/{userId}")
	UserResponse getUserById(@PathVariable("userId") Integer userId);

}