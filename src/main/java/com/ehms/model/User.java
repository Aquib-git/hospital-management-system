package com.ehms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/** Application user stored in {@code user_table} (credentials are stored as plain text for now). */
@Entity
@Data
@Table(name="user_table")
public class User {
	
	@Id
	private int user_id;
	
	
	@Column(name="USER_NAME")
	private String UserName;
	
	
	@Column(name="USER_EMAIL")
	private String UserEmail;
	
	@Column(name="USER_PASSWORD")
	private String UserPassword;

}
