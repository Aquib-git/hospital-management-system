package com.ehms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/**
 * Application user stored in {@code user_table}.
 * <p>
 * The email is the login name and must be unique. {@code userPassword} holds a
 * BCrypt hash, never the plain-text password.
 */
@Entity
@Data
@Table(name="user_table")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int user_id;
	
	
	@Column(name="USER_NAME")
	private String userName;
	
	
	@Column(name="USER_EMAIL", unique = true, nullable = false)
	private String userEmail;
	
	/** BCrypt hash of the password. */
	@Column(name="USER_PASSWORD", nullable = false)
	private String userPassword;

}
