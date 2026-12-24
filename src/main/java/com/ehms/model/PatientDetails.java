package com.ehms.model;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;


	/** Patient record (table {@code PATIENT_DETAILS}). Work in progress: no {@code @Id} defined yet. */
	@Entity
	@Data
	@Table(name="PATIENT_DETAILS")
	public class PatientDetails {
		
		
		private int P_id;
		
		private String P_Name;
		
		private String P_Emailid;
		
		private String P_Department;
		
		private int P_Contact;
		
		private String P_Disease;
		
		private String P_EnableStatus;
}
