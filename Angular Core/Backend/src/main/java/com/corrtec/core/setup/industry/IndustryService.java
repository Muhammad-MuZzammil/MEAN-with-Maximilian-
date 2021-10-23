
/**
 * 
 */
package com.corrtec.core.setup.industry;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.core.setup.goods.GoodsModel;

/**
 * The service class for the
 * {@link com.corrtec.core.setup.industry.IndustryModel IndustryModel} entity.
 * <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Shahid Ali
 */
@Service
public class IndustryService extends BaseService<IndustryModel> {

	IndustryRepository industryRepository;
	ILoggerService logger;

	@Autowired
	public IndustryService(IndustryRepository industryRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(industryRepository, logger);
		tableID = EnmSysTable.INDUSTRY; // Setting base class's TableID / ModuleID for audit logging
		this.industryRepository = industryRepository;
	}

	@Override
	public long getSysSeq(IndustryModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(IndustryModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(IndustryModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(IndustryModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(IndustryModel objModel) {

		return objModel.getStatus();
	};

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<IndustryModel> getLookup(int status, Pageable pageable) {

		return industryRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<IndustryModel> getLookup(List<Integer> status, Pageable pageable) {

		return industryRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<IndustryModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return industryRepository.findAllByStatusNotIn(status, pageable);
	}
}
