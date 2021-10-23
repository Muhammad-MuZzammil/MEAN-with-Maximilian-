package com.corrtec.corrrisk.autoapprovalrule.dealautoapprovalaudit;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface DealAutoApprovalAuditRepository 
	extends BaseRepository<DealAutoApprovalAuditModel, Long>, CustomizedBaseRepository<DealAutoApprovalAuditModel, Long> {
	
	//Always a single record or none (therefore java.util.List is NOT used here)
	DealAutoApprovalAuditModel findByDealSysSeq(long dealSysSeq);
	
}
