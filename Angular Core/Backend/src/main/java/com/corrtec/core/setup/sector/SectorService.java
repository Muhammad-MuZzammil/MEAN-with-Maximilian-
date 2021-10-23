/**
 * 
 */
package com.corrtec.core.setup.sector;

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
import com.corrtec.core.setup.riskratingtier.RiskRatingTierModel;

/**
 * The service class for the {@link com.corrtec.core.setup.sector.SectorModel
 * SectorModel} entity. <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Zeeshan Ali
 */
@Service
public class SectorService extends BaseService<SectorModel> {

	SectorRepository sectorRepository;
	ILoggerService logger;

	@Autowired
	public SectorService(SectorRepository sectorRepository, @Qualifier("setupLogService") ILoggerService logger) {

		super(sectorRepository, logger);
		tableID = EnmSysTable.SECTOR; // Setting base class's TableID / ModuleID for audit logging
		this.sectorRepository = sectorRepository;
	}

	@Override
	public long getSysSeq(SectorModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(SectorModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(SectorModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(SectorModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(SectorModel objModel) {

		return objModel.getStatus();
	};

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SectorModel> getLookup(int status, Pageable pageable) {

		return sectorRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SectorModel> getLookup(List<Integer> status, Pageable pageable) {

		return sectorRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SectorModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return sectorRepository.findAllByStatusNotIn(status, pageable);
	}

}
