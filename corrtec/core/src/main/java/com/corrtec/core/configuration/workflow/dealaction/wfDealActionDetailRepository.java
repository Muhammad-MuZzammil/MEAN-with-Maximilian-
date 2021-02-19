package com.corrtec.core.configuration.workflow.dealaction;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.workflow.wfDealActionModel;
import com.corrtec.corrrisk.transaction.TransCollateralModel;



@Repository
public interface wfDealActionDetailRepository extends BaseRepository<wfDealActionDetailModel, Long>, CustomizedBaseRepository<wfDealActionDetailModel, Long>{


	

//	@Query("Select wfd from wfDealActionDetailModel wfd where wfd.wfdealactionmodel.fromStatus= :fromStatus AND wfd.wfdealactionmodel.toStatus = :toStatus AND wfd.wfdealactionmodel.dlType = :dealType order by wfd.actionSequence")
//	List<wfDealActionDetailModel> findAllByStatusFromAndTo(@Param ("fromStatus") long fromStatus,@Param ("toStatus") long toStatus,@Param ("dealType") long dealType);
	
	List<wfDealActionDetailModel> findAll();
}
