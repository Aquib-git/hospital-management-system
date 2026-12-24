package com.ehms.repositories;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ehms.model.PatientDetails;

/** Spring Data JPA repository for {@link PatientDetails}, plus the aggregates used by the dashboard. */
@Repository
public interface PatientRepository extends JpaRepository<PatientDetails, Integer> {

	/** Number of patients per disease, largest first. Each row is {@code [disease, count]}. */
	@Query("select p.P_Disease, count(p) from PatientDetails p group by p.P_Disease order by count(p) desc")
	List<Object[]> countByDisease();

	/** Patients with the highest ids first (the newest records); limit with the {@code Pageable}. */
	@Query("select p from PatientDetails p order by p.P_id desc")
	List<PatientDetails> findLatest(Pageable pageable);

}
