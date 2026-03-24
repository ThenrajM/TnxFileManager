package com.netz.ReconTxns.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.PersonDetails;


@Repository
public interface PersonDetailsRepository  extends CrudRepository<PersonDetails,String> {
	
	@Transactional
	@Query(value = "SELECT * FROM PERSONDETAILS", nativeQuery = true)
	public List<PersonDetails> getPersonDetails();
	

}
