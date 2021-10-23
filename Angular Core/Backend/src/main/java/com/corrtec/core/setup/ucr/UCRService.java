/**
 * 
 */
package com.corrtec.core.setup.ucr;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.core.setup.riskratingtier.RiskRatingTierModel;
import com.corrtec.core.setup.sector.SectorModel;
import com.corrtec.core.setup.ucrappfor.UCRappForRepository;

/**
 * The service class for the {@link com.corrtec.core.setup.ucr.UCRModel UCRModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Shahid Siddiqui
 */
@Service
public class UCRService extends BaseService<UCRModel>{
	
	UCRRepository UCRRepository;
	UCRappForRepository UCRappForRepository;
	ILoggerService logger;
	
	@Autowired
	public UCRService(UCRRepository UCRRepository, UCRappForRepository UCRappForRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(UCRRepository, logger);
		tableID = EnmSysTable.RISK_RATING; //Setting base class's TableID / ModuleID for audit logging
		this.UCRRepository = UCRRepository;
		this.UCRappForRepository=UCRappForRepository;
	}

	@Override
	public long getSysSeq(UCRModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	@Override
	public int getVersionNo(UCRModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(UCRModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(UCRModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(UCRModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UCRModel> getLookup(int status, Pageable pageable) {

		return UCRRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UCRModel> getLookup(List<Integer> status, Pageable pageable) {

		return UCRRepository.findAllByStatusIn(status, pageable);
	}
	
//	@Transactional(propagation = Propagation.NOT_SUPPORTED)
//	public Iterable<UCRModel> getid(Iterable<Long> sysSeq)  {
//
//		tableID = EnmSysTable.RISK_RATING; //Setting base class's TableID / ModuleID for audit logging		
//		Iterable<UCRModel> modelObjects = UCRRepository.findAllById(sysSeq);
//		return modelObjects;
//	}
	

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<UCRModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return UCRRepository.findAllByStatusNotIn(status, pageable);
	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void deleteappfor(long parentsysSeq) {
		//taskID = EnmSysTask.DELETE;
		UCRappForRepository.deleteByucrSysSeq(parentsysSeq);	
	}

	public Iterable<UCRModel> getid(Iterable<Long> sysSeq) {
		// TODO Auto-generated method stub
		return null;
	}

	public Iterable<UCRModel> getUcrList(List<Long> uCRSysSeqs) {
		
		return UCRRepository.findAllBySysSeqIn(uCRSysSeqs);
	}

//	public List<UCRModel> getUcrList(long i) {
//		// TODO Auto-generated method stub
//		return UCRRepository.findAllBySysSeqIn(i);
//	}

//	public RiskRatingTierModel getByRiskRatingId(long id) {
//		Iterable<UCRModel> modelObjects = UCRRepository.findAllByrrtSysSeq(id);
//		return null;
//	}
}
