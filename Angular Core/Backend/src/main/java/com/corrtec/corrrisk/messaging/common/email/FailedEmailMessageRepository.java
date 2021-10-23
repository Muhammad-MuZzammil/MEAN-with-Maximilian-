package com.corrtec.corrrisk.messaging.common.email;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface FailedEmailMessageRepository
		extends BaseRepository<FailedEmailMessageModel, Long>, CustomizedBaseRepository<FailedEmailMessageModel, Long> {

//	@Transactional
	@Modifying
	@Query("Delete FROM FailedEmailMessageModel FEM WHERE FEM.sysSeq IN (:ids)")
	void deleteBySysSeq(@Param("ids") List<Long> ids);

}