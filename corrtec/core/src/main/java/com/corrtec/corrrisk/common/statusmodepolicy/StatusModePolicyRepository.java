package com.corrtec.corrrisk.common.statusmodepolicy;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusModePolicyRepository extends PagingAndSortingRepository<StatusModePolicyModel, Long>{
	
	
//	@Query("SELECT NEW com.corrtec.corrrisk.common.DistInfoDto "
//			+ "(trx_dist.sysSeq,trx_dist.distType,trx_dist.prntDlType,"
//			+ "trx_dist.trxSysSeq,trx_dist.trxPbSysSeq,trx_dist.trxAmdSysSeq,trx_dist.trxPbAmdSysSeq," 
//			+ "trx_dist.amount,trx_dist.amountCv,trx_dist.balAmount,trx_dist.balAmountCv,trx_dist.status,trx_dist.secStatus,trx_dist.lstActnStatus) "
//			+ "FROM DistributionModel trx_dist WHERE trx_dist.sysSeq =:sysSeq")
//	@Query("SELECT NEW com.corrtec.corrrisk.common.statusmodepolicy.StatusModePolicyModel"
//			+ "(sts_mod.sysSeq,sts_mod.statusModeCode,sts_mod.dealStatus) "
//			+ "FROM StatusModePolicyModel sts_mod WHERE sts_mod.statusModeCode =:statusModeCode and sts_mode.dealStatus =:dealStatus")
	
	@Query("Select sts_mod from StatusModePolicyModel sts_mod "
			+ " WHERE sts_mod.statusModeCode =:statusModeCode" )
	public StatusModePolicyModel findByStatusModeCode(long statusModeCode);

//	@Query("Select sts_mod from StatusModePolicyModel sts_mod "
//			+ " WHERE sts_mod.statusModeCode =:statusModeCode AND sts_mod.dealStatus =:dealStatus")
//	public List<StatusModePolicyModel> getDetailByStatusModeAndStatus(@Param("statusModeCode") long statusModeCode,@Param("dealStatus") int dealStatus);
}
