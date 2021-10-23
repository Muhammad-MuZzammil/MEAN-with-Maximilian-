package com.corrtec.core.limits.agreementlimitsetup.externallimit;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.cblimitreservation.CBLimitSysSeqDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationDetailDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitSysSeqDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.CommonComputations;
import com.corrtec.corrrisk.transaction.TransComputations;
import com.corrtec.corrrisk.transaction.TransactionService;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitService;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;

/**
 * @author m. ali
 *
 */
@Service
public class ExternalLimitUVService extends  LimitBaseService<ExternalLimitUVModel, ExternalLimitModel>{

	
	
	@Autowired
	ExternalLimitUVRepository externalLimitUVRepository;
	ExternalLimitRepository externalLimitRepository;
	ExternalLimitMapper externalLimitMapper;
	//AgreementLimitService agreementLimitService;
	//TransactionService transactionService;
	
	@Autowired
	AgreementLimitUVRepository agreementLimitUVRepository;
	
	@Autowired
	public ExternalLimitUVService(ExternalLimitUVRepository externalLimitUVRepository, ExternalLimitRepository externalLimitRepository,
			ExternalLimitMapper externalLimitMapper,/* AgreementLimitService agreementLimitService,*/@Qualifier("limitLogService") ILoggerService logger/* ,TransactionService transactionService*/) {
		super(externalLimitUVRepository, externalLimitRepository, logger);
		this.tableID = EnmSysTable.AGREEMENT_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.externalLimitUVRepository = externalLimitUVRepository;
		this.externalLimitRepository = externalLimitRepository;
		this.externalLimitMapper = externalLimitMapper;
		//this.agreementLimitService = agreementLimitService;
		//this.transactionService = transactionService;
	}


	@Override
	public long getSysSeq(ExternalLimitUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(ExternalLimitUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(ExternalLimitUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(ExternalLimitUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(ExternalLimitUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(ExternalLimitUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(ExternalLimitModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(ExternalLimitModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(ExternalLimitModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public ExternalLimitModel mapUnverifiedModelToVerifiedModel(ExternalLimitUVModel unverifiedModel) {
		return externalLimitMapper.externalLimitUVModelToExternalLimitModel(unverifiedModel);
	}

	@Override
	public ExternalLimitUVModel mapVerifiedModelToUnverifiedModel(ExternalLimitModel verifiedModel) {
		return externalLimitMapper.externalLimitModelToExternalLimitUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ExternalLimitUVModel update(long id, ExternalLimitUVModel objModel) {
		secondaryTaskID =  EnmSysTask.MODIFY;
		Optional<AgreementLimitUVModel> agreementLimitUVModel = agreementLimitUVRepository.findById(objModel.getAgreementSysSeq());
		if(agreementLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(agreementLimitUVModel.get().getSysSeq(), agreementLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
		EnmSysStatus.Modified);
		}
		return super.update(id, objModel);
	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ExternalLimitUVModel add(ExternalLimitUVModel objModel) {
		secondaryTaskID =  EnmSysTask.ADD;
		objModel.setStatus(10);
		
      ////HERE CALLING A METHOD B4 ADD. CHECK WHETHER PARENT EXISTS OR NOT
		
		////IF EXISTS THN GET ITS SYSS SEQ ELSE ADD AND GRAB THE SYS SEQ.
		objModel.setBlockAmtCV(objModel.getBlockAmtCV() == null ?  BigDecimal.ZERO : objModel.getBlockAmtCV());
		objModel.setUtilizeAmtCV(objModel.getUtilizeAmtCV() == null ?  BigDecimal.ZERO : objModel.getUtilizeAmtCV());
		objModel.setSubmitAmtCV(objModel.getSubmitAmtCV() == null ?  BigDecimal.ZERO : objModel.getSubmitAmtCV());
		objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq()));
		
		if (objModel.getLimitName() != "EXTERNALSB" ) {
			objModel.setLmtEntity(11);//<---UNDERWRITER LIMIT ENTITY
		}
		Optional<AgreementLimitUVModel> agreementLimitUVModel = agreementLimitUVRepository.findById(objModel.getAgreementSysSeq());
		if(agreementLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(agreementLimitUVModel.get().getSysSeq(), agreementLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.add(objModel);

		
	}

///////new is diamond	
@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
public ExternalLimitUVModel add(ExternalLimitUVModel objModel, int flag) {
	secondaryTaskID =  EnmSysTask.ADD;
	objModel.setStatus(10);

   ////HERE CALLING A METHOD B4 ADD. CHECK WHETHER PARENT EXISTS OR NOT
	
	////IF EXISTS THN GET ITS SYSS SEQ ELSE ADD AND GRAB THE SYS SEQ.
////objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq()));
	if (objModel.getLimitName() != "EXTERNALSB" ) {
		objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq()));
		objModel.setLmtEntity(11);//<---UNDERWRITER LIMIT ENTITY
	}
	System.out.println("--------called add method-------------------------------------------------------------");
	return super.add(objModel);
		  
}
	////////////////////////	
///////OLD IS GOLD ADD OVERRIDED MTHOD.	
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public ExternalLimitUVModel add(ExternalLimitUVModel objModel, int flag) {
//		secondaryTaskID =  EnmSysTask.ADD;
//		objModel.setStatus(10);
//		
//        /////HERE CALLING A METHOD B4 ADD. CHECK WHETHER PARENT EXISTS OR NOT
//		
//		////IF EXISTS THN GET ITS SYSS SEQ ELSE ADD AND GRAB THE SYS SEQ.
//		objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq(),objModel.getGlobalAllocAmt(),objModel.getGlobalAllocAmtCV()));
//		if (objModel.getLimitName() != "EXTERNALSB" ) {
//			objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq(),new BigDecimal(0),new BigDecimal(0)));
//		}
//		System.out.println("--------called add method-------------------------------------------------------------");
//		return super.add(objModel);
//		  
//	}	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		secondaryTaskID =  EnmSysTask.DELETE;
		ExternalLimitUVModel externalLimitUVModel = super.getDetail(pvlsysSeq);
		ExternalLimitModel externalLimitModel = externalLimitRepository.findById(pvlsysSeq).get();


		Optional<AgreementLimitUVModel> agreementLimitUVModel = agreementLimitUVRepository.findById(pvlsysSeq);
		if(agreementLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(agreementLimitUVModel.get().getSysSeq(), agreementLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		super.delete(pvlsysSeq, pviversionNo+1);
		externalLimitRepository.delete(externalLimitModel);
	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID =  EnmSysTask.REVERT_CHANGES;
		Optional<AgreementLimitUVModel> agreementLimitUVModel = agreementLimitUVRepository.findById(sysSeq);
		if(agreementLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(agreementLimitUVModel.get().getSysSeq(), agreementLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		return super.revertChanges(sysSeq, versionNo);
	}
	
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		secondaryTaskID =  EnmSysTask.VERIFY;
		Long returnedSysSeq =  super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
			
		
		return returnedSysSeq;

	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public ExternalLimitDto getDetail(Long sysSeq) {

		ExternalLimitDto modelObjects = externalLimitUVRepository.getDetail(sysSeq);
		return modelObjects;

	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<ExternalLimitDto> getAllDetail(Long agrSysSeq) {

		List<ExternalLimitDto> modelObjects = externalLimitUVRepository.getExternalLimitAllDetail(agrSysSeq);
		return modelObjects;

	}

	// new is diamond		
		//@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
		public long addExternalLimitIfNotExists(Long agreementSysSeq) {
			ParentRecDto parentRecDto = externalLimitUVRepository.chkParent(agreementSysSeq);
			ExternalLimitUVModel ReturnModel = new ExternalLimitUVModel();

			
			//AgreementLimitUVModel agreementLimitUVModels = agreementLimitService.getDetail(agreementSysSeq);
			
			
			ExternalLimitUVModel externalLimitUVModel = new ExternalLimitUVModel();
			if(parentRecDto == null) {
				
				externalLimitUVModel.setAgreementSysSeq(agreementSysSeq);
//				if (agreementLimitUVModels.getAgreementAmountCV() != null )
//				{
//					externalLimitUVModel.setAllocationAmt(agreementLimitUVModels.getAgreementAmount());
//					externalLimitUVModel.setAllocationAmtCV(agreementLimitUVModels.getAgreementAmountCV());
//				}
//				else
//				{
//				
//				}
				externalLimitUVModel.setAllocationAmt(new BigDecimal(2000));
				externalLimitUVModel.setAllocationAmtCV(new BigDecimal(2000));
				externalLimitUVModel.setBlockAmtCV(new BigDecimal(0));
				externalLimitUVModel.setSubmitAmtCV(new BigDecimal(0));
				externalLimitUVModel.setUtilizeAmtCV(new BigDecimal(0));			
				externalLimitUVModel.setCode("LT");
				externalLimitUVModel.setCodeValue("EXTERNALSB");
				externalLimitUVModel.setCodeValueDesc("FACILITY AGREEMENT LIMIT (EXTERNAL)");
				externalLimitUVModel.setCodeValueSysSeq("23");
				externalLimitUVModel.setHierarchy(1);
				externalLimitUVModel.setLimitKey("EXTERNALSB");
				externalLimitUVModel.setLimitName("EXTERNALSB ");
				externalLimitUVModel.setLimitState(1);
				externalLimitUVModel.setLmtEntity(1);
				externalLimitUVModel.setParentSysSeq(null);
				externalLimitUVModel.setStatus(10);
				externalLimitUVModel.setUwSysSeq(null);
				externalLimitUVModel.setVersionNo(1);
				
				ReturnModel = super.add(externalLimitUVModel);
				return ReturnModel.getSysSeq();
				}
			else
				return parentRecDto.getSysSeq();
			
			
			
		}
	
		
///////////////////////////old is gold.
//	//@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public long addExternalLimitIfNotExists(Long agreementSysSeq,BigDecimal globalAllocAmt, BigDecimal globalAllocAmtCV) {
//		ParentRecDto parentRecDto = externalLimitUVRepository.chkParent(agreementSysSeq);
//		ExternalLimitUVModel ReturnModel = new ExternalLimitUVModel();
//
//		
//		//AgreementLimitUVModel agreementLimitUVModels = agreementLimitService.getDetail(agreementSysSeq);
//		
//		
//		ExternalLimitUVModel externalLimitUVModel = new ExternalLimitUVModel();
//		if(parentRecDto == null) {
//			
//			externalLimitUVModel.setAgreementSysSeq(agreementSysSeq);
//
//			externalLimitUVModel.setAllocationAmt(globalAllocAmt);
//			externalLimitUVModel.setAllocationAmtCV(globalAllocAmtCV);
//			externalLimitUVModel.setBlockAmtCV(new BigDecimal(0));
//			externalLimitUVModel.setSubmitAmtCV(new BigDecimal(0));
//			externalLimitUVModel.setUtilizeAmtCV(new BigDecimal(0));			
//			externalLimitUVModel.setCode("LT");
//			externalLimitUVModel.setCodeValue("EXTERNALSB");
//			externalLimitUVModel.setCodeValueDesc("FACILITY AGREEMENT LIMIT (EXTERNAL)");
//			externalLimitUVModel.setCodeValueSysSeq("23");
//			externalLimitUVModel.setHierarchy(1);
//			externalLimitUVModel.setLimitKey("EXTERNALSB");
//			externalLimitUVModel.setLimitName("EXTERNALSB");
//			externalLimitUVModel.setLimitState(1);
//			externalLimitUVModel.setLmtEntity(1);
//			externalLimitUVModel.setParentSysSeq(null);
//			externalLimitUVModel.setStatus(10);
//			externalLimitUVModel.setUwSysSeq(null);
//			externalLimitUVModel.setVersionNo(1);
//			
//			ReturnModel = super.add(externalLimitUVModel);
//			return ReturnModel.getSysSeq();
//			}
//		else
//			return parentRecDto.getSysSeq();
//		
//		
//		
//	}
	
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.SUPPORTS)	
	public ExternalLimitUVModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		ExternalLimitUVModel tretModel = null;
		AgreementLimitUVModel tmodelObject = agreementLimitUVRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
		//	if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
					tmodelObject.setVersionNo(tmodelObject.getVersionNo() + 1);
				}
		//	} else {
		//		throw new CorrCustomException("generic.ConcurrencyException", null);
		//	}
			tmodelObject = agreementLimitUVRepository.save(tmodelObject);
		}
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}
	
	@Transactional(propagation = Propagation.REQUIRED)
	public List<ExternalUWLimitGridDto> getUnderWriterList(Long agrSysSeq) {

		List<ExternalUWLimitGridDto> modelObjects = externalLimitUVRepository.getUnderWriterList(agrSysSeq);
	

		
		//for (int i = 0; i < modelObjects.size(); i++) {
			//System.out.println(modelObjects.get(1).getUwSysSeq());
			//CPViewMoreDetailDto trxCPViewMoreDetailDto = transComputations.FindBasicInfoForCounterParty(modelObjects.get(1).getUwSysSeq(), 1L);
		//CPViewMoreDetailDto trxCPViewMoreDetailDto = transComputations.FindBasicInfoForCounterParty(26978L, 12L);
		
		//CPViewMoreDetailDto trxCPViewMoreDetailDto = transactionService.getCPViewMoreDetail(26978l, 12l);
		
	//	trxCPViewMoreDetailDto.toString();
			//modelObjects.get(i).setNK(trxCPViewMoreDetailDto.getDcrCustGrpSysSeq());
		//}
		
		return modelObjects;

	}

	
	}




