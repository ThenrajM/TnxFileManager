package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.AtmNotesCount;

@Repository
public interface AtmNotesCountRepository extends CrudRepository<AtmNotesCount,Integer> 
{
	@Transactional
	@Query(value = "select * from AtmNotesCount order by atmId,DATE1,time",
            nativeQuery=true
    )
	public List<AtmNotesCount> listAllSorted();
}
