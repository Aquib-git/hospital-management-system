package com.ehms.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ehms.model.DoctorDetails;
import com.ehms.model.HospitalDetails;
import com.ehms.model.PatientDetails;
import com.ehms.repositories.DoctorRepository;
import com.ehms.repositories.HospitalRepository;
import com.ehms.repositories.PatientRepository;

/**
 * Inserts fictional sample doctors, patients and hospitals so the dashboard has
 * something to show on a fresh database.
 * <p>
 * Runs only when {@code ehms.demo-data.enabled=true} and only if all three tables
 * are empty, so it never touches existing data. Set the property to {@code false}
 * to turn it off.
 */
@Component
@ConditionalOnProperty(name = "ehms.demo-data.enabled", havingValue = "true")
public class DemoDataLoader implements CommandLineRunner {

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private HospitalRepository hospitalRepository;

	@Override
	@Transactional
	public void run(String... args) {
		if (doctorRepository.count() > 0 || patientRepository.count() > 0 || hospitalRepository.count() > 0) {
			return; // real data present: leave it alone
		}

		hospitalRepository.saveAll(List.of(
				hospital(1, "City General Hospital", "General Medicine", "Downtown", "12 Main Street", 22001100),
				hospital(2, "Lakeside Medical Center", "Cardiology", "Lakeside", "48 Lake Road", 22002200),
				hospital(3, "Green Valley Clinic", "Pediatrics", "Green Valley", "7 Park Avenue", 22003300)));

		String[][] doctors = {
				// name, department, status
				{"Dr. Sara Khan", "Cardiology", "Active"},
				{"Dr. Omar Ali", "Cardiology", "Active"},
				{"Dr. Priya Nair", "Pediatrics", "Active"},
				{"Dr. John Mathew", "Orthopedics", "Active"},
				{"Dr. Fatima Noor", "Neurology", "Inactive"},
				{"Dr. Ravi Kumar", "General Medicine", "Active"},
				{"Dr. Aisha Rahman", "General Medicine", "Active"},
				{"Dr. David Lee", "Orthopedics", "Inactive"},
				{"Dr. Meera Joshi", "Pediatrics", "Active"},
				{"Dr. Hassan Saleh", "Nephrology", "Active"},
		};
		List<DoctorDetails> doctorRows = new ArrayList<>();
		for (int i = 0; i < doctors.length; i++) {
			doctorRows.add(doctor(i + 1, doctors[i][0], doctors[i][1], doctors[i][2]));
		}
		doctorRepository.saveAll(doctorRows);

		String[][] patients = {
				// name, department, disease
				{"Ahmed Yusuf", "Cardiology", "Hypertension"},
				{"Neha Sharma", "General Medicine", "Diabetes"},
				{"Karim Haddad", "Cardiology", "Hypertension"},
				{"Lina Farouk", "Pediatrics", "Asthma"},
				{"Arjun Das", "Orthopedics", "Fracture"},
				{"Maria Gomez", "General Medicine", "Diabetes"},
				{"Yousef Badr", "Nephrology", "Kidney Stones"},
				{"Sana Iqbal", "Pediatrics", "Asthma"},
				{"Tom Wilson", "General Medicine", "Diabetes"},
				{"Noor Ahmed", "Neurology", "Migraine"},
				{"Vikram Singh", "Cardiology", "Hypertension"},
				{"Huda Kareem", "General Medicine", "Influenza"},
		};
		List<PatientDetails> patientRows = new ArrayList<>();
		for (int i = 0; i < patients.length; i++) {
			patientRows.add(patient(i + 1, patients[i][0], patients[i][1], patients[i][2]));
		}
		patientRepository.saveAll(patientRows);
	}

	private static HospitalDetails hospital(int id, String name, String department, String location,
			String address, int contact) {
		HospitalDetails h = new HospitalDetails();
		h.setH_id(id);
		h.setH_Name(name);
		h.setH_Department(department);
		h.setH_Location(location);
		h.setH_Address(address);
		h.setH_Contact(contact);
		h.setH_Emailid("info" + id + "@example.com");
		return h;
	}

	private static DoctorDetails doctor(int id, String name, String department, String status) {
		DoctorDetails d = new DoctorDetails();
		d.setD_id(id);
		d.setD_Name(name);
		d.setD_Department(department);
		d.setD_EnableStatus(status);
		d.setD_Contact(50000000 + id);
		d.setD_Emailid("doctor" + id + "@example.com");
		return d;
	}

	private static PatientDetails patient(int id, String name, String department, String disease) {
		PatientDetails p = new PatientDetails();
		p.setP_id(id);
		p.setP_Name(name);
		p.setP_Department(department);
		p.setP_Disease(disease);
		p.setP_EnableStatus("Active");
		p.setP_Contact(60000000 + id);
		p.setP_Emailid("patient" + id + "@example.com");
		return p;
	}

}
