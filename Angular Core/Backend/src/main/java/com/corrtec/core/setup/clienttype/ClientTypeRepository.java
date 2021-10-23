package com.corrtec.core.setup.clienttype;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.applicant.ApplicantModel;

@Repository
public interface ClientTypeRepository
		extends BaseRepository<ClientTypeModel, Long>, CustomizedBaseRepository<ClientTypeModel, Long> {

	Page<ClientTypeModel> findAllByStatus(int status, Pageable pageable);

	Page<ClientTypeModel> findAllByStatusIn(List<Integer> status, Pageable pageable);

	Page<ClientTypeModel> findAllByStatusNotIn(List<Integer> status, Pageable pageable);

}
