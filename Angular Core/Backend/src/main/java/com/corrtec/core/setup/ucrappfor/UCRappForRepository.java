package com.corrtec.core.setup.ucrappfor;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.setup.applicablefee.ApplicableFeeModel;

@Repository
public interface UCRappForRepository extends BaseRepository<UCRappForModel, Long>, CustomizedBaseRepository<UCRappForModel, Long> {
	 @Transactional
	Long deleteByucrSysSeq(long prdctSysSeq);
}
