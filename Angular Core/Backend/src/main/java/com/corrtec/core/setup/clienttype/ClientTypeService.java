package com.corrtec.core.setup.clienttype;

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
import com.corrtec.core.setup.cityplace.CityPlaceModel;

/**
 * The service class for the
 * {@link com.corrtec.core.setup.clienttype.ClientTypeModel ClientType} entity.
 * <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Taimoor Adil
 */
@Service
public class ClientTypeService extends BaseService<ClientTypeModel> {

	ClientTypeRepository clientTypeRepository;
	ILoggerService logger;

	@Autowired
	public ClientTypeService(ClientTypeRepository clientTypeRepository,
			@Qualifier("setupLogService") ILoggerService logger) {
		super(clientTypeRepository, logger);
		tableID = EnmSysTable.CLIENT_TYPE; // Setting base class's TableID / ModuleID for audit logging
		this.clientTypeRepository = clientTypeRepository;
	}

	@Override
	public long getSysSeq(ClientTypeModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(ClientTypeModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(ClientTypeModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(ClientTypeModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(ClientTypeModel objModel) {

		return objModel.getStatus();
	};

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ClientTypeModel> getLookup(int status, Pageable pageable) {

		return clientTypeRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ClientTypeModel> getLookup(List<Integer> status, Pageable pageable) {

		return clientTypeRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ClientTypeModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return clientTypeRepository.findAllByStatusNotIn(status, pageable);
	}

}
