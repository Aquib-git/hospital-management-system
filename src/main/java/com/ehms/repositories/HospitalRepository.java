package com.ehms.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ehms.model.HospitalDetails;

/** Spring Data JPA repository for {@link HospitalDetails}. */
@Repository
public interface HospitalRepository extends JpaRepository<HospitalDetails, Integer> {

	/** All hospitals ordered by name. */
	@Query("select h from HospitalDetails h order by h.H_Name")
	List<HospitalDetails> findAllSorted();

}
