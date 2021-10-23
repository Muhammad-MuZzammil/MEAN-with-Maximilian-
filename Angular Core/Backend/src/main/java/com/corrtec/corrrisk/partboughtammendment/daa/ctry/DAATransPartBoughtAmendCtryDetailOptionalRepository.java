package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryDetailOptionalModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Repository
public interface DAATransPartBoughtAmendCtryDetailOptionalRepository
		extends JpaRepository<DAATransPartBoughtAmendCtryDetailOptionalModel, Long> {

	
	@Query("Select daa from DAATransPartBoughtAmendCtryDetailOptionalModel daa " + " INNER JOIN daa.daaTransPartBoughtAmendCtryModel  "
			+ " where daa.daaTransPartBoughtAmendCtryModel.dealSysSeq= :pbAmendId")
	List<DAATransPartBoughtAmendCtryDetailOptionalModel> findAllCtryDetailOptByDealSysSeq(long pbAmendId);
	
	
	
	long deleteByDaaTransPartBoughtAmendCtryModelDealSysSeq(long dealSysSeq);

}
