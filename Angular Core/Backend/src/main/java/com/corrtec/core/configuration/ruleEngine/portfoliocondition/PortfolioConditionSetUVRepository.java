package com.corrtec.core.configuration.ruleEngine.portfoliocondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;


import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PortfolioConditionSetUVRepository extends BaseRepository<PortfolioConditionSetUVModel,Long> {

	
	List<PortfolioConditionSetUVModel> findAllByPortfolioLimitModelSysSeq(long portfolioSysSeq);

	void deleteByPortfolioSysSeq(long portfolioSysSeq);
	
	@Query("select PCSM.sysSeq from PortfolioConditionSetUVModel PCSM "
	 		+ "where PCSM.portfolioSysSeq = :portfolioSysSeq")
	List<Long> findAllIdsByPortfolioSysSeq(long portfolioSysSeq);

 

	
}
