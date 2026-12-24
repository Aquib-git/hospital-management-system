package com.ehms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ehms.model.User;
import com.ehms.repositories.UserRepository;

/** Service layer over {@link UserRepository}: CRUD plus registration and login checks. */
@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	//Get All Users
	public List<User> findAll(){
		return userRepository.findAll();
	}	
	
	//Get User By Id
	public Optional<User> findById(int id) {
		return userRepository.findById(id);
	}	
	
	//Delete User
	public void delete(int id) {
		userRepository.deleteById(id);
	}
	
	//Update User
	public void save(User user) {
		userRepository.save(user);
	}

	/** Returns true if an account with this email (any case) already exists. */
	public boolean emailExists(String email) {
		return userRepository.findByUserEmail(normalize(email)).isPresent();
	}

	/**
	 * Creates a new account. The email is stored lower-cased and the password is
	 * stored as a BCrypt hash. Callers must validate the input first.
	 */
	public User register(String name, String email, String rawPassword) {
		User user = new User();
		user.setUserName(name.trim());
		user.setUserEmail(normalize(email));
		user.setUserPassword(passwordEncoder.encode(rawPassword));
		return userRepository.save(user);
	}

	/**
	 * Checks an email/password pair.
	 *
	 * @return the matching user, or empty if the email is unknown or the password is wrong
	 */
	public Optional<User> authenticate(String email, String rawPassword) {
		if (email == null || rawPassword == null) {
			return Optional.empty();
		}
		return userRepository.findByUserEmail(normalize(email))
				.filter(u -> passwordEncoder.matches(rawPassword, u.getUserPassword()));
	}

	private static String normalize(String email) {
		return email == null ? null : email.trim().toLowerCase();
	}

}
