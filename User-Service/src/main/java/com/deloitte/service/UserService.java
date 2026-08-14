package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueDTO;
import com.deloitte.entity.User;


public interface UserService {

	User createUser(User user);
	List<User> getAllUsers();
	User getUserById(Integer userId);
	User updateUser(Integer userId, User user);
	void deleteUser(Integer userId);
	User login(String email, String password);
	public List<IssueDTO> getIssuesByUserId(Integer userId);
	public List<IssueDTO> getIssuesByName(String username);
}
