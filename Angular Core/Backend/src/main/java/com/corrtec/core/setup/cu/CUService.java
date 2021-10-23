/**
 * 
 */
package com.corrtec.core.setup.cu;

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
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.core.setup.country.CountryModel;

/**
 * The service class for the {@link com.corrtec.core.setup.cu.CUModel CUModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author SGD
 */
@Service
public class CUService extends BaseService<CUModel>{
	
	CURepository cuRepository;
	ILoggerService logger;
	
	@Autowired
	public CUService(CURepository cuRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(cuRepository, logger);
		tableID = EnmSysTable.CONTROLLING_UNIT;
		this.cuRepository = cuRepository;
	}

	@Override
	public long getSysSeq(CUModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(CUModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(CUModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(CUModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(CUModel objModel)	{
		
		return objModel.getStatus() ;
	};
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CUModel> getLookup(int status, Pageable pageable) {

		return cuRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CUModel> getLookup(List<Integer> status, Pageable pageable) {

		return cuRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CUModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return cuRepository.findAllByStatusNotIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Long getCUSysSeqForUser(Long userSysSeq) {
		return cuRepository.getCUSysSeqForUser(userSysSeq);
	}
	
}
