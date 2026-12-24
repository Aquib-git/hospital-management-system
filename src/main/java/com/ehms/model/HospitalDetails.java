package com.ehms.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;


	/**
	 * Hospital/branch record (table {@code HOSPITAL_DETAILS}), primary key {@code H_id}.
	 */
	@Entity
	@Data
	@Table(name="HOSPITAL_DETAILS")
	public class HospitalDetails {
		
		
		@Id
		private int H_id;
		
		private String H_Name;
		
		private String H_Emailid;
		
		private String H_Department;
		
		private String H_Location;
		
		private int H_Contact;
	
		private String H_Address;

}
