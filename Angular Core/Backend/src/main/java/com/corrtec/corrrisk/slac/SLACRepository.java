//package com.corrtec.corrrisk.slac;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import com.corrtec.corrrisk.transaction.TransLACDto;
//import com.corrtec.corrrisk.transaction.TransactionModel;
//@Repository
//public interface SLACRepository extends JpaRepository<TransLACDto, Long>{
//	
//	
//
//    ////////////////////////////////////////////////////////////////////
//	/////////////////////START SLAC WORK////////////////////////////////
//	////////////////////////////////////////////////////////////////////
//	@Query(nativeQuery=true)
//    public List<TransLACDto> getSLAC(@Param("custCode") long custCode, @Param("cPCode") long cPCode, @Param("pCPCode") long pCPCode, @Param("dCRCode") long dCRCode);
//	//////////////////////END SLAC WORK/////////////////////////////////
//
//
//}
