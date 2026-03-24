package com.netz.ReconTxns.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.netz.ReconTxns.Model.TcTcrObject1;

@Repository
public interface TcTcrObject1Repository extends CrudRepository<TcTcrObject1,Integer>
{
	@Query(value = "SELECT * FROM switestmc where substr(fileName,9,8)= :date "+
			"and substr(de2,1,1)='4' and substr(de2,1,6) "+
			"not in ('548089','567151','567260','577184','586822','495261','431697','436131','453308','492669','606065','600439','613316','628787')",
            nativeQuery=true
    )
    public List<TcTcrObject1> getObj1(@Param("date") String date);
	
    /*@Query(value = "SELECT * FROM switestmc where substr(fileName,9,8)= :date "+
			"and substr(de2,1,1)='4' and substr(de2,1,6) "+
			"in ('548089','567151','567260','577184','586822','495261','431697','436131','453308','492669','606065','600439','613316','628787')",
            nativeQuery=true
    )
    public List<TcTcrObject1> getObj1(@Param("date") String date);*/
}
