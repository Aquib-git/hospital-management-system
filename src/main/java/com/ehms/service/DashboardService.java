package com.ehms.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import com.ehms.repositories.DoctorRepository;
import com.ehms.repositories.HospitalRepository;
import com.ehms.repositories.PatientRepository;
import com.ehms.repositories.UserRepository;

/**
 * Collects everything the dashboard page shows: totals, chart series and the
 * doctor / patient / hospital tables. All numbers come from the database.
 */
@Service
public class DashboardService {

	/** How many of the newest patients the dashboard lists. */
	private static final int LATEST_PATIENTS = 10;

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private HospitalRepository hospitalRepository;

	@Autowired
	private UserRepository userRepository;

	/** Adds the dashboard data to the model under the names the template uses. */
	@Transactional(readOnly = true)
	public void fillModel(Model model) {
		// Stat cards
		model.addAttribute("totalDoctors", doctorRepository.count());
		model.addAttribute("activeDoctors", doctorRepository.countActive());
		model.addAttribute("totalPatients", patientRepository.count());
		model.addAttribute("totalHospitals", hospitalRepository.count());
		model.addAttribute("totalUsers", userRepository.count());

		// Chart series: parallel label/value lists, serialized to JSON in the template
		List<Object[]> byDepartment = doctorRepository.countByDepartment();
		model.addAttribute("departmentLabels", labels(byDepartment));
		model.addAttribute("departmentCounts", counts(byDepartment));

		List<Object[]> byDisease = patientRepository.countByDisease();
		model.addAttribute("diseaseLabels", labels(byDisease));
		model.addAttribute("diseaseCounts", counts(byDisease));

		// Tables
		model.addAttribute("doctors", doctorRepository.findAllSorted());
		model.addAttribute("latestPatients", patientRepository.findLatest(PageRequest.of(0, LATEST_PATIENTS)));
		model.addAttribute("hospitals", hospitalRepository.findAllSorted());
	}

	/** First column of {@code [label, count]} rows; null labels are shown as "Unknown". */
	private static List<String> labels(List<Object[]> rows) {
		List<String> labels = new ArrayList<>();
		for (Object[] row : rows) {
			labels.add(row[0] == null ? "Unknown" : row[0].toString());
		}
		return labels;
	}

	/** Second column of {@code [label, count]} rows. */
	private static List<Long> counts(List<Object[]> rows) {
		List<Long> counts = new ArrayList<>();
		for (Object[] row : rows) {
			counts.add(((Number) row[1]).longValue());
		}
		return counts;
	}

}
