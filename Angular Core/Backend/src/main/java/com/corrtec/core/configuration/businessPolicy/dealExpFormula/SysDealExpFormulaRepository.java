package com.corrtec.core.configuration.businessPolicy.dealExpFormula;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface  SysDealExpFormulaRepository extends BaseRepository<SysDealExpFormulaModel,Long>,CustomizedBaseRepository<SysDealExpFormulaModel, Long>{
	
	
	@Query(" Select sdef from SysDealExpFormulaModel sdef where sdef.dealTypeSysSeq =:dealTypeSysSeq")
	public List<SysDealExpFormulaModel> findExpFormulaByDealTypeSysSeq(long dealTypeSysSeq);

	List<SysDealExpFormulaModel> findAll();
}
