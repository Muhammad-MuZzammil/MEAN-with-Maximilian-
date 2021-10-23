package com.corrtec.corrrisk.common.dealdualoprrule;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



/**
 * @author Natesh Kumar
 *
 */
@Repository
public interface DealDualOprRuleRepository extends PagingAndSortingRepository<DealDualOprRuleModel, Long> {
	
//@Query("SELECT NEW com.corrtec.corrrisk.common.dealdualoprrule.DealDualOprRuleDTO "
//		+ "(dm.isDual, dm.isDualOprBySameUser ) "
//		+ "FROM DealDualOprRuleModel dm "
//		+ "JOIN dm.statusModel st JOIN dm.dealTypeModel dt "
//		+ "WHERE dm.status =:status AND dm.DlTypeSysSeq =:dealTypeSysSeq")
//public DealDualOprRuleDTO isDualStatus(@Param("status") long status, @Param("dealTypeSysSeq") long dealTypeSysSeq);
	
public DealDualOprRuleModel findByStatusAndDlTypeSysSeq(long status, long dlTypeSysSeq);
}
