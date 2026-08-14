package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.deloitte.entity.User;
import com.deloitte.repository.UserRepository;
import com.deloitte.service.UserService;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.client.IssueClient;
import com.deloitte.dto.IssueDTO;


@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private IssueClient issueClient;

	@Override
	public User createUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(Integer userId) {
		return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
	}

	@Override
	public User updateUser(Integer id, User user) {

        User existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setProfile(user.getProfile());
        existingUser.setRole(user.getRole());

        return userRepository.save(existingUser);
    }

	@Override
	public void deleteUser(Integer userId) {
		userRepository.deleteById(userId);
	}

	@Override
	public User login(String email, String password) {
		User user = userRepository.findByEmail(email);
		if(user == null || !user.getPassword().equals(password)) {
			throw new UserNotFoundException("Invalid email or password!!");
		}
		return user;
	}
	
	@Override
	public List<IssueDTO> getIssuesByUserId(Integer userId) {
		return issueClient.getIssuesByAssignee(userId);
	}

	@Override
	public List<IssueDTO> getIssuesByName(String username) {
		User user = userRepository.findByName(username);
		if (user == null) {
			throw new UserNotFoundException("User not found with username: " + username);
		}
		return issueClient.getIssuesByAssignee(user.getUserId());
	}

}
