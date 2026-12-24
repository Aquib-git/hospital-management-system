package com.ehms.model;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;


	/**
	 * Hospital/branch record. Work in progress: no {@code @Id} defined yet and the
	 * table name currently points to {@code PATIENT_DETAILS}.
	 */
	@Entity
	@Data
	@Table(name="PATIENT_DETAILS")
	public class HospitalDetails {
		
		
		private int H_id;
		
		private String H_Name;
		
		private String H_Emailid;
		
		private String H_Department;
		
		private String H_Location;
		
		private int H_Contact;
	
		private String H_Address;

}
