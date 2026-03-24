package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.netz.ReconTxns.Model.JournalByChannel;

@Repository
public interface JournalByChannelRepository extends CrudRepository<JournalByChannel, Integer> 
{
	@Query(value = "select * from JournalByChannel partition (A01H01)",
            nativeQuery=true
    )
	public List<JournalByChannel> getChannelA01H01();
	
	@Query(value = "select * from JournalByChannel partition (A01NF1)",
	    nativeQuery=true
	)
	public List<JournalByChannel> getChannelA01NF1();
	
	@Query(value = "select * from JournalByChannel partition (P01H01)",
            nativeQuery=true
    )
	public List<JournalByChannel> getChannelP01H01();
	
	@Query(value = "select * from JournalByChannel partition (P01MC1)",
            nativeQuery=true
    )
	public List<JournalByChannel> getChannelP01MC1();
	
	@Query(value = "select * from JournalByChannel partition (P01V01)",
            nativeQuery=true
    )
	public List<JournalByChannel> getChannelP01V01();
	
	@Query(value = "select * from JournalByChannel partition (MC1H01)",
            nativeQuery=true
    )
	public List<JournalByChannel> getChannelMC1H01();
	
	@Query(value = "select * from JournalByChannel partition (V01H01)",
            nativeQuery=true
    )
	public List<JournalByChannel> getChannelV01H01();
	
	@Query(value = "select * from JournalByChannel partition (NF1H01)",
            nativeQuery=true
    )
	public List<JournalByChannel> getChannelNF1H01();

	@Modifying
	@Transactional
	@Query(value = "INSERT INTO JournalByChannelHist (`JournalByChannelHist`.`sno`,`JournalByChannelHist`.`amount`,`JournalByChannelHist`.`branch`,`JournalByChannelHist`.`cOrD`,`JournalByChannelHist`.`contraId`,`JournalByChannelHist`.`date`,`JournalByChannelHist`.`entityId`,`JournalByChannelHist`.`institution`,`JournalByChannelHist`.`keyId`,`JournalByChannelHist`.`majorHead`,`JournalByChannelHist`.`narration`,`JournalByChannelHist`.`subHead`,`JournalByChannelHist`.`time`,`JournalByChannelHist`.`channel`,`JournalByChannelHist`.`o_d`,`JournalByChannelHist`.`revisedDate`,`JournalByChannelHist`.`entryTo`)" + 
			"SELECT `JournalByChannel`.`sno`,`JournalByChannel`.`amount`,`JournalByChannel`.`branch`,`JournalByChannel`.`cOrD`,`JournalByChannel`.`contraId`,`JournalByChannel`.`date`,`JournalByChannel`.`entityId`,`JournalByChannel`.`institution`,`JournalByChannel`.`keyId`,`JournalByChannel`.`majorHead`,`JournalByChannel`.`narration`,`JournalByChannel`.`subHead`,`JournalByChannel`.`time`,`JournalByChannel`.`channel`,`JournalByChannel`.`o_d`,`JournalByChannel`.`revisedDate`,`JournalByChannel`.`entryTo`" + 
			"FROM JournalByChannel",
            nativeQuery=true
    )
	public void moveToHist();
	
	@Modifying
	@Transactional
	@Query(value = "truncate JournalByChannel",
            nativeQuery=true
    )
	public void deleteDayEnd();	
}