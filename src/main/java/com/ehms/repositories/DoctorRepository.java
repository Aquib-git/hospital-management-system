package com.ehms.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ehms.model.DoctorDetails;

/** Spring Data JPA repository for {@link DoctorDetails}, plus the aggregates used by the dashboard. */
@Repository
public interface DoctorRepository extends JpaRepository<DoctorDetails, Integer> {

	/** Number of doctors per department, largest first. Each row is {@code [department, count]}. */
	@Query("select d.D_Department, count(d) from DoctorDetails d group by d.D_Department order by count(d) desc")
	List<Object[]> countByDepartment();

	/** Number of doctors whose status is {@code Active} (any case). */
	@Query("select count(d) from DoctorDetails d where upper(d.D_EnableStatus) = 'ACTIVE'")
	long countActive();

	/** All doctors ordered by department, then name. */
	@Query("select d from DoctorDetails d order by d.D_Department, d.D_Name")
	List<DoctorDetails> findAllSorted();

}
