package com.corrtec.core.setup.riskfeetype;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.lgd.LGDModel;


@Repository
public interface RiskFeeTypeRepository extends BaseRepository<RiskFeeTypeModel, Long>, CustomizedBaseRepository<RiskFeeTypeModel, Long>{

	Page<RiskFeeTypeModel> findAllByStatus(int status, Pageable pageable);
	
	Page<RiskFeeTypeModel> findAllByStatusIn(List<Integer> status, Pageable pageable);
	
	Page<RiskFeeTypeModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);
}
