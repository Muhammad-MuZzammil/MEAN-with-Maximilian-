package com.corrtec.corrrisk.common.excessapprovalrequest;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ExcessApprovalRequestRepository extends PagingAndSortingRepository <ExcessApprovalRequestModel, Long> {

	
  @Query("SELECT NEW com.corrtec.corrrisk.common.excessapprovalrequest.ExcessApprovalRequestDto "
		+"(excessReq.sysSeq, excessReq.dlTypeSysSeq, excessReq.trxSysSeq, excessReq.trxAmdSysSeq,  excessReq.trxPbSysSeq, excessReq.trxPbAmdSysSeq, excessReq.trxDistSysSeq, excessReq.commentText, excessReq.status, excessReq.rqstDate, excessReq.excessFor, excessReq.excessRqstType, trx.balAmount, trx.balAmountCv, dt.dealTypeCode, dt.dealTypeName) "
		+"FROM ExcessApprovalRequestModel excessReq "
		+"LEFT JOIN excessReq.transactionModel trx LEFT JOIN excessReq.partBoughtModel pb "
		+" JOIN excessReq.dealtypeModel dt LEFT JOIN excessReq.distModel dist "
		+"WHERE excessReq.trxSysSeq =:sysSeq OR excessReq.trxPbSysSeq =:sysSeq OR excessReq.trxDistSysSeq =:sysSeq ")	

 public ExcessApprovalRequestDto getExcessApprovalRequestByTrxOrPbOrDistSysSeq(@Param("sysSeq") Long sysSeq);


  @Query("SELECT NEW com.corrtec.corrrisk.common.excessapprovalrequest.ExcessApprovalRequestDto "
		+"(excessReq.sysSeq, excessReq.dlTypeSysSeq, excessReq.trxSysSeq, excessReq.trxAmdSysSeq, excessReq.trxPbSysSeq, excessReq.trxPbAmdSysSeq, excessReq.trxDistSysSeq, excessReq.commentText, excessReq.status, excessReq.rqstDate, excessReq.excessFor, excessReq.excessRqstType, trx.balAmount, trx.balAmountCv, dt.dealTypeCode, dt.dealTypeName) "
		+"FROM ExcessApprovalRequestModel excessReq "
		+"LEFT JOIN excessReq.transactionModel trx LEFT JOIN excessReq.partBoughtModel pb "
		+" JOIN excessReq.dealtypeModel dt LEFT JOIN excessReq.distModel dist "
		+"WHERE (excessReq.trxSysSeq =:sysSeq OR excessReq.trxPbSysSeq =:sysSeq) AND excessReq.excessFor =:excessFor")	
  

 public ExcessApprovalRequestDto getExcessApprovalRequestByExcessFor(@Param("sysSeq") Long sysSeq, @Param("excessFor") int excessFor);

  

  @Modifying
	@Query("UPDATE TransactionModel trx SET trx.secStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateSecStatusOfTrx(@Param("transId") Long prntDealSysSeq,
			@Param("status") long status);
  
  @Modifying
	@Query("UPDATE TransactionModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateStatusOfTrx(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status);

	@Modifying
	@Query("UPDATE PartBoughtModel trx SET trx.secStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateSecStatusOfPb(@Param("transId") Long prntDealSysSeq,
			@Param("status") long status);
	
	@Modifying
	@Query("UPDATE PartBoughtModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateStatusOfPb(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status); 

	  @Modifying
		@Query("UPDATE TransactionAmendmentModel trx_Amd SET trx_Amd.secStatus =:status "
				+ "WHERE trx_Amd.sysSeq = :trans_Amd_Id")
		public int updateSecStatusOfTrx_Amd(@Param("trans_Amd_Id") Long prntDealSysSeq,
				@Param("status") long status);
	  
	  @Modifying
		@Query("UPDATE TransactionAmendmentModel trx_Amd SET trx_Amd.status =:status "
				+ "WHERE trx_Amd.sysSeq = :trans_Amd_Id")
		public int updateStatusOfTrx_Amd(@Param("trans_Amd_Id") Long prntDealSysSeq,
				@Param("status") int status);

		@Modifying
		@Query("UPDATE PartBoughtAmmendmentModel trx_PB_Amd SET trx_PB_Amd.secStatus =:status "
				+ "WHERE trx_PB_Amd.sysSeq = :trans_PB_Amd_Id")
		public int updateSecStatusOfPb_Amd(@Param("trans_PB_Amd_Id") Long prntDealSysSeq,
				@Param("status") long status);
		
		@Modifying
		@Query("UPDATE PartBoughtAmmendmentModel trx_PB_Amd SET trx_PB_Amd.status =:status "
				+ "WHERE trx_PB_Amd.sysSeq = :trans_PB_Amd_Id")
		public int updateStatusOfPb_Amd(@Param("trans_PB_Amd_Id") Long prntDealSysSeq,
				@Param("status") int status); 

	
	
	@Modifying
	@Query("UPDATE ExcessApprovalRequestModel excessReq SET excessReq.status =:status "
			+ "WHERE (excessReq.trxSysSeq =:sysSeq OR excessReq.trxPbSysSeq =:sysSeq) AND excessReq.excessFor =:excessFor")
	public int updateStatusOfExcessRequest(@Param("sysSeq") Long sysSeq,
			@Param("status") int status,@Param("excessFor") int excessFor); 	
	
	@Query("SELECT CASE  WHEN count(excessReq)> 0 THEN true ELSE false END FROM ExcessApprovalRequestModel excessReq WHERE (excessReq.trxSysSeq = :sysSeq OR excessReq.trxPbSysSeq =:sysSeq) AND excessReq.excessFor =:excessFor AND excessReq.status =:status ")
	public boolean existsRecord(@Param("sysSeq") Long sysSeq, @Param("excessFor") int excessFor,@Param("status") int status);
   
	
	@Modifying
	@Query("DELETE FROM  ExcessApprovalRequestModel excessReq WHERE excessReq.trxSysSeq =:sysSeq OR excessReq.trxPbSysSeq =:sysSeq")
	void deleteByTrxSysSeqORPbSysSeq(@Param("sysSeq") Long sysSeq);
	
	
}
