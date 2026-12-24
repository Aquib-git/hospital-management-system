package com.ehms.repositories;

import org.springframework.stereotype.Repository;

import com.ehms.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data JPA repository for {@link User} entities. */
@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	
	
}
