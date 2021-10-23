package com.corrtec.core.setup.riskfeetype;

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
import com.corrtec.core.setup.lgd.LGDModel;


/**
 * The service class for the {@link com.corrtec.core.setup.riskfeetype.RiskFeeTypeModel RiskFeeTypeModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Afreen Ekraam
 */
@Service
public class RiskFeeTypeService extends BaseService<RiskFeeTypeModel>{

	RiskFeeTypeRepository riskFeeTypeRepository;
	ILoggerService logger;
	
	@Autowired
	public RiskFeeTypeService(RiskFeeTypeRepository riskFeeTypeRepository, @Qualifier("setupLogService") ILoggerService logger) {
		super(riskFeeTypeRepository, logger);
		tableID = EnmSysTable.FEE_TYPE;
		this.riskFeeTypeRepository=riskFeeTypeRepository;
	}
	
	
	@Override
	public long getSysSeq(RiskFeeTypeModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(RiskFeeTypeModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(RiskFeeTypeModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(RiskFeeTypeModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(RiskFeeTypeModel objModel)	{
		
		return objModel.getStatus() ;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<RiskFeeTypeModel> getLookup(int status, Pageable pageable) {

		return riskFeeTypeRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<RiskFeeTypeModel> getLookup(List<Integer> status, Pageable pageable) {

		return riskFeeTypeRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<RiskFeeTypeModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return riskFeeTypeRepository.findAllByStatusNotIn(status, pageable);
	}
}
