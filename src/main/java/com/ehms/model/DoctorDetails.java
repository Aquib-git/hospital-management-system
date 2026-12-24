package com.ehms.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/** Doctor record (table {@code DOCTOR_DETAILS}). Primary key {@code D_id}. */
@Entity
@Data
@Table(name="DOCTOR_DETAILS")
public class DoctorDetails {
	
	
	@Id
	private int D_id;
	
	private String D_Name;
	
	private String D_Emailid;
	
	private String D_Department;
	
	private int D_Contact;
	
	private String D_EnableStatus;

}
