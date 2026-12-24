package com.ehms.repositories;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.ehms.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data JPA repository for {@link User} entities. */
@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	/** Finds a user by login email (case-sensitive; emails are stored lower-cased). */
	Optional<User> findByUserEmail(String userEmail);
	
}
