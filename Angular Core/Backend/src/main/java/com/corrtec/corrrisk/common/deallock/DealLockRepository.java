package com.corrtec.corrrisk.common.deallock;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


/**
 * @author Natesh Kumar
 *
 */
@Repository
public interface DealLockRepository extends PagingAndSortingRepository<DealLockModel, Long> {

	

	@Query("SELECT NEW com.corrtec.corrrisk.common.deallock.DealLockDetailDto "
			+"(dl.sysSeq, dl.trxSysSeq, dl.trxPbSysSeq, dl.trxDistSysSeq, dl.dlTypeSysSeq, dl.lockBySysSeq, dl.lockId, dl.lockOn, dl.expireOn, usr.username,usr.name, CASE WHEN usr.username != :username THEN 1 ELSE 0 END,CASE WHEN usr.username = :username THEN 1 ELSE 0 END, CASE WHEN dl.lockId = 30 THEN 1 ELSE 0 END ) "
			+"FROM DealLockModel dl "
			+"LEFT JOIN dl.transactionModel trx LEFT JOIN dl.partBoughtModel pb "
			+"JOIN dl.userModel usr JOIN dl.dealtypeModel dt LEFT JOIN dl.distModel dist "
			+"WHERE dl.trxSysSeq =:sysSeq OR dl.trxPbSysSeq =:sysSeq OR dl.trxDistSysSeq =:sysSeq")
	
public DealLockDetailDto getDealLockByTrxOrPbOrDistSysSeq (@Param("sysSeq") Long sysSeq, @Param("username") String username );

	
	
	
	@Modifying
	@Query("DELETE FROM  DealLockModel dl WHERE (dl.trxSysSeq =:sysSeq OR dl.trxPbSysSeq =:sysSeq OR dl.trxDistSysSeq =:sysSeq) AND dl.lockBySysSeq=:usersysSeq AND dl.lockId=:lockId ")
	void deleteByTrxOrPbOrDistSysSeq(@Param("sysSeq") Long sysSeq, @Param("usersysSeq") Long usersysSeq, @Param("lockId") int lockId);

@Modifying
@Query("DELETE FROM  DealLockModel dl WHERE dl.trxSysSeq =:sysSeq OR dl.trxPbSysSeq =:sysSeq OR dl.trxDistSysSeq =:sysSeq")
void deleteByTrxOrPbOrDistSysSeq(@Param("sysSeq") Long sysSeq);

@Modifying
@Query("DELETE FROM  DealLockModel dl WHERE (dl.trxSysSeq =:sysSeq OR dl.trxPbSysSeq =:sysSeq OR dl.trxDistSysSeq =:sysSeq) AND dl.lockId =:lockId")
void deleteByTrxOrPbOrDistSysSeq(@Param("sysSeq") Long sysSeq,@Param("lockId")int lockId);

@Modifying
@Query("DELETE FROM  DealLockModel dl WHERE dl.lockId =:lockId AND dl.lockBySysSeq = "
		+ "(SELECT usr.sysSeq FROM dl.userModel usr WHERE usr.username =:username) AND dl.dlTypeSysSeq =:dlSysSeq")
void releaseAllLocks(@Param("username") String username,@Param("lockId")int lockId,@Param("dlSysSeq")Long dlSysSeq );


@Modifying
@Query("DELETE FROM  DealLockModel dl WHERE dl.lockId in (10,20) AND dl.lockBySysSeq = "
		+ "(SELECT usr.sysSeq FROM dl.userModel usr WHERE usr.username =:username)")
void releaseAutoAndParentLocks(@Param("username") String username );


	@Query("SELECT CASE  WHEN count(dlock)> 0 THEN true ELSE false END FROM DealLockModel dlock WHERE dlock.trxSysSeq = :sysSeq OR dlock.trxPbSysSeq =:sysSeq OR dlock.trxDistSysSeq =:sysSeq")
	public boolean isLockExists(@Param("sysSeq") Long sysSeq);


@Modifying
	@Query("UPDATE TransactionModel trx SET trx.secStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateSecStatusOfTrx(@Param("transId") Long dealSysSeq,
			@Param("status") long status);

@Modifying
	@Query("UPDATE TransactionModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateStatusOfTrx(@Param("transId") Long dealSysSeq,
			@Param("status") int status);

	@Modifying
	@Query("UPDATE PartBoughtModel trx SET trx.secStatus =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateSecStatusOfPb(@Param("transId") Long dealSysSeq,
			@Param("status") long status);
	
	@Modifying
	@Query("UPDATE PartBoughtModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	public int updateStatusOfPb(@Param("transId") Long dealSysSeq,
			@Param("status") int status); 

	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.status =:status "
			+ "WHERE trx.sysSeq = :transId")
	int updateStatusOfDist(@Param("transId") Long sysSeq,
			@Param("status") int status);
	
	@Modifying
	@Query("UPDATE DistributionModel trx SET trx.secStatus =:secStatus "
			+ "WHERE trx.sysSeq = :transId")
	int updateSecStatusOfDist(@Param("transId") Long sysSeq,
			@Param("secStatus") long secStatus);
	
	
	@Query("SELECT count(*) FROM DealLockModel dl where dl.lockId <> 30 ")
	public Integer getDealLockCountForProcess();
	
	@Modifying
	@Query("Delete FROM DealLockModel dl WHERE  dl.lockId <> 30")
	public Integer deleteLockDealsByProcess();
	
	
	
}
