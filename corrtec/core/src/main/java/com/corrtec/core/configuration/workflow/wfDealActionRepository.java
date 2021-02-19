/**
 * 
 */
package com.corrtec.core.configuration.workflow;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.workflow.dealaction.wfDealActionDetailModel;

/**
 * @author Asad Sheikh
 *
 */

@Repository
public interface wfDealActionRepository
		extends BaseRepository<wfDealActionModel, Long>, CustomizedBaseRepository<wfDealActionModel, Long> {

//	@Query("Select da.sysSeq from wfDealActionModel da where da.fromStatus= :fromStatus AND da.toStatus = :toStatus AND da.dlType = :dealType and da.isLmtCheckEnabled=1")
//	Long findDealActionSysSeq(@Param("fromStatus") long fromStatus,
//			@Param("toStatus") long toStatus, @Param("dealType") long dealType);
	List<wfDealActionModel> findAll();
}