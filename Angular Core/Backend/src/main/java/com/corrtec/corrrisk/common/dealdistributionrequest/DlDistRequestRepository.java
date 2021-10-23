package com.corrtec.corrrisk.common.dealdistributionrequest;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Optional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface DlDistRequestRepository extends PagingAndSortingRepository<DlDistRequestModel, Long> {
//			+"(dlReq.sysSeq, dlReq.trxSysSeq, dlReq.trxPbSysSeq, dlReq.trxAmdSysSeq, dlReq.trxPbAmdSysSeq, dlReq.usrSysSeq, dlReq.rqstDate, dlReq.rqstType, dlReq.nominalPcnt, dlReq.coverType, dlReq.isPulledBack, dlReq.isCmptd, dlReq.remarks, dlReq.dlTypeSysSeq, dt.dealTypeCode, dt.dealTypeName, trx.balAmount, trx.balAmountCv, usr.name ) "
//			+"LEFT JOIN dlReq.transactionModel trx LEFT JOIN dlReq.partBoughtModel pb "
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestDetailDto "
			+"(dlReq.sysSeq, dlReq.trxSysSeq, dlReq.trxPbSysSeq, dlReq.trxAmdSysSeq, dlReq.trxPbAmdSysSeq, dlReq.usrSysSeq, dlReq.rqstDate, dlReq.rqstType, dlReq.nominalPcnt, dlReq.coverType, dlReq.isPulledBack, dlReq.isCmptd, dlReq.remarks, dlReq.dlTypeSysSeq, dt.dealTypeCode, dt.dealTypeName, usr.name ) "
			+"FROM DlDistRequestModel dlReq "
			+"JOIN dlReq.userModel usr JOIN dlReq.dealtypeModel dt "
			+"WHERE dlReq.trxSysSeq =:sysSeq OR dlReq.trxPbSysSeq =:sysSeq OR dlReq.trxPbAmdSysSeq =:sysSeq OR dlReq.trxAmdSysSeq =:sysSeq ")

public DlDistRequestDetailDto	getDlDistRequestByDealSysSeq (@Param("sysSeq") Long sysSeq);

//	@Query("SELECT NEW com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestDetailDto "
//			+"(dlReq.sysSeq, dlReq.trxSysSeq, dlReq.trxPbSysSeq, dlReq.trxAmdSysSeq, dlReq.trxPbAmdSysSeq, dlReq.usrSysSeq, dlReq.rqstDate, dlReq.rqstType, dlReq.nominalPcnt, dlReq.coverType, dlReq.isPulledBack, dlReq.isCmptd, dlReq.remarks, dlReq.dlTypeSysSeq, dt.dealTypeCode, dt.dealTypeName, trx.balAmount, trx.balAmountCv, usr.name ) "
//			+"FROM DlDistRequestModel dlReq "
//			+"LEFT JOIN dlReq.transactionModel trx LEFT JOIN dlReq.partBoughtModel pb "
//			+"JOIN dlReq.userModel usr JOIN dlReq.dealtypeModel dt "
//			+"WHERE dlReq.trxPbSysSeq =:trxPbSysSeq")
//
//public DlDistRequestDetailDto	getDlDistRequestByPbSysSeq (@Param("trxPbSysSeq") Long trxPbSysSeq);

//
//@Query("SELECT NEW com.corrtec.corrrisk.common.dealdistributionrequest.DlDistRequestModel "
//		+"(dl.sysSeq,dl.trxSysSeq,dl.trxPbSysSeq,dl.trxAmdSysSeq,dl.trxPbAmdSysSeq,dl.usrSysSeq,dl.rqstDate,dl.rqstType,dl.nominalPcnt,dl.coverType,dl.isPulledBack, dl.isCmptd,dl.remarks,dl.dlTypeSysSeq) "
//		+"FROM DlDistRequestModel dl "
//		+"LEFT JOIN dl.transactionModel trx LEFT JOIN dl.partBoughtModel pb "
//		+"JOIN dl.userModel usr JOIN dl.dealtypeModel dt "
//		+"WHERE dl.trxSysSeq =:id OR dl.trxPbSysSeq =:id")
//
// public DlDistRequestModel findByTrxOrPbSysSeq(@Param("id") Long id);
	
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
	@Query("UPDATE TransactionAmendmentModel trx SET trx.secStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateSecStatusOfTA(@Param("transId") Long prntDealSysSeq,
			@Param("status") long status);
	
	@Modifying
	@Query("UPDATE TransactionAmendmentModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateStatusOfTA(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status);
	
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.secStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateSecStatusOfPbAmd(@Param("transId") Long prntDealSysSeq,
			@Param("status") long status);
	
	@Modifying
	@Query("UPDATE PartBoughtAmmendmentModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateStatusOfPbAmd(@Param("transId") Long prntDealSysSeq,
			@Param("status") int status);
	
	@Modifying
	@Query("UPDATE DlDistRequestModel reqModel SET reqModel.isCmptd =:isCmptd "
			+ "WHERE reqModel.sysSeq =:sysSeq ")
	public void updateDlDistRequestIsCmptd(int isCmptd,long sysSeq);
	
}
