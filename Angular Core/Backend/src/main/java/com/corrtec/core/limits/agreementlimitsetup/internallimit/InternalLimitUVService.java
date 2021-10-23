package com.corrtec.core.limits.agreementlimitsetup.internallimit;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Pageable;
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
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitReservationDetailDto;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.CounterPartyLookupForCBLimitDto;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitService;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitUVRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.ParentRecDto;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitUVModel;

/**
 * @author m. ali
 *
 */
@Service
public class InternalLimitUVService extends  LimitBaseService<InternalLimitUVModel, InternalLimitModel>{

	@Autowired
	InternalLimitUVRepository internalLimitUVRepository;
	InternalLimitRepository internalLimitRepository;
	InternalLimitMapper internalLimitMapper;
	//AgreementLimitService agreementLimitService;
	
    @Autowired
	AgreementLimitUVRepository agreementLimitUVRepository;
	@Autowired
	public InternalLimitUVService(InternalLimitUVRepository internalLimitUVRepository, InternalLimitRepository internalLimitRepository,
			InternalLimitMapper internalLimitMapper,  @Qualifier("limitLogService") ILoggerService logger) {
		super(internalLimitUVRepository, internalLimitRepository, logger);
		this.tableID = EnmSysTable.AGREEMENT_LIMIT; // Setting base class's TableID / ModuleID for audit logging
		this.internalLimitUVRepository = internalLimitUVRepository;
		this.internalLimitRepository = internalLimitRepository;
		this.internalLimitMapper = internalLimitMapper;
		//this.agreementLimitService = agreementLimitService;

	}


	@Override
	public long getSysSeq(InternalLimitUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(InternalLimitUVModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(InternalLimitUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(InternalLimitUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(InternalLimitUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(InternalLimitUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(InternalLimitModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(InternalLimitModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(InternalLimitModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public InternalLimitModel mapUnverifiedModelToVerifiedModel(InternalLimitUVModel unverifiedModel) {
		return internalLimitMapper.internalLimitUVModelToInternalLimitModel(unverifiedModel);
	}

	@Override
	public InternalLimitUVModel mapVerifiedModelToUnverifiedModel(InternalLimitModel verifiedModel) {
		return internalLimitMapper.internalLimitModelToInternalLimitUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public InternalLimitUVModel update(long id, InternalLimitUVModel objModel) {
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
	public InternalLimitUVModel add(InternalLimitUVModel objModel) {
		secondaryTaskID =  EnmSysTask.ADD;
		objModel.setStatus(10);
		

		Optional<AgreementLimitUVModel> agreementLimitUVModel = agreementLimitUVRepository.findById(objModel.getAgreementSysSeq());
		
        ////HERE CALLING A METHOD B4 ADD. CHECK WHETHER PARENT EXISTS OR NOT
		
		////IF EXISTS THN GET ITS SYSS SEQ ELSE ADD AND GRAB THE SYS SEQ.
		
		if (objModel.getLimitName() != "INTERNALSB" ) {
			objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq(),agreementLimitUVModel.get().getGlobalInternalAmount(),agreementLimitUVModel.get().getGlobalInternalAmountCV()));

			objModel.setLmtEntity(11);//<---UNDERWRITER LIMIT ENTITY
		}
		if(agreementLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {

		updateParentStatus(agreementLimitUVModel.get().getSysSeq(), agreementLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
		}
		objModel.setBlockAmtCV(objModel.getBlockAmtCV() == null ?  BigDecimal.ZERO : objModel.getBlockAmtCV());
		objModel.setUtilizeAmtCV(objModel.getUtilizeAmtCV() == null ?  BigDecimal.ZERO : objModel.getUtilizeAmtCV());
		objModel.setSubmitAmtCV(objModel.getSubmitAmtCV() == null ?  BigDecimal.ZERO : objModel.getSubmitAmtCV());
		return super.add(objModel);
	}
///////OLD IS GOLD ADD OVERRIDED MTHOD.	
	//@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	//public InternalLimitUVModel add(InternalLimitUVModel objModel, int flag) {
	//	secondaryTaskID =  EnmSysTask.ADD;
	//	objModel.setStatus(10);
	//	
    //   ////HERE CALLING A METHOD B4 ADD. CHECK WHETHER PARENT EXISTS OR NOT
	//	
	//	////IF EXISTS THN GET ITS SYSS SEQ ELSE ADD AND GRAB THE SYS SEQ.
	//	////objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq()));
	//	if (objModel.getLimitName() != "INTERNALSB" ) {
	//		objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq()));
	//	}
	//	System.out.println("--------called add method-------------------------------------------------------------");
	//	return super.add(objModel);
		  
	//}
	////////////////////////
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public InternalLimitUVModel add(InternalLimitUVModel objModel, int flag) {
		secondaryTaskID =  EnmSysTask.ADD;
		objModel.setStatus(10);
		
		if (objModel.getLimitName() != "INTERNALSB" ) {
			objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq()));
			objModel.setLmtEntity(11);//<---UNDERWRITER LIMIT ENTITY
		}
		System.out.println("--------called add method-------------------------------------------------------------");


		//Optional<AgreementLimitUVModel> agreementLimitUVModel = agreementLimitUVRepository.findById(objModel.getAgreementSysSeq());

        ////HERE CALLING A METHOD B4 ADD. CHECK WHETHER PARENT EXISTS OR NOT
		
		////IF EXISTS THN GET ITS SYSS SEQ ELSE ADD AND GRAB THE SYS SEQ.
		
		//if (objModel.getLimitName() != "INTERNALLSB" ) {
		//	objModel.setParentSysSeq(addExternalLimitIfNotExists(objModel.getAgreementSysSeq(),agreementLimitUVModel.get().getGlobalInternalAmount(),agreementLimitUVModel.get().getGlobalInternalAmountCV()));
		//}
		//System.out.println("--------called add method-------------------------------------------------------------");
		
		
		return super.add(objModel);
		
		  
	}	
	/////////////////////////////
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		secondaryTaskID =  EnmSysTask.DELETE;
		InternalLimitUVModel internalLimitUVModel = super.getDetail(pvlsysSeq);
		InternalLimitModel internalLimitModel = internalLimitRepository.findById(pvlsysSeq).get();

		
		super.delete(pvlsysSeq, pviversionNo+1);
		Optional<AgreementLimitUVModel> agreementLimitUVModel = agreementLimitUVRepository.findById(pvlsysSeq);
		if(agreementLimitUVModel.get().getStatus() == EnmSysStatus.Verified.getStatusIdInt()) {
		updateParentStatus(agreementLimitUVModel.get().getSysSeq(), agreementLimitUVModel.get().getVersionNo(), EnmSysTask.MODIFY,
				EnmSysStatus.Modified);
	}
		internalLimitRepository.delete(internalLimitModel);
	}
	
	/////////////////////////////
	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq) {
		secondaryTaskID =  EnmSysTask.DELETE;
	  
		
	ParentRecDto parentRecDto = internalLimitUVRepository.chkExternalUW(pvlsysSeq);
	if (parentRecDto != null)
	{
		throw new CorrCustomException("UW_EXTERNAL_ALREADY_EXISTS", null);
	}
	else
	{
		 super.delete(pvlsysSeq);
	}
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
	public InternalLimitDto getDetail(Long sysSeq) {

		InternalLimitDto modelObjects = internalLimitUVRepository.getDetail(sysSeq);
		return modelObjects;

	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<InternalLimitDto> getAllDetail(Long agrSysSeq) {

		List<InternalLimitDto> modelObjects = internalLimitUVRepository.getInternalLimitAllDetail(agrSysSeq);
		return modelObjects;

	}


// OLD IS GOLD.		
//	//@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public long addExternalLimitIfNotExists(Long agreementSysSeq) {
//		ParentRecDto parentRecDto = internalLimitUVRepository.chkParent(agreementSysSeq);
//		InternalLimitUVModel ReturnModel = new InternalLimitUVModel();
//
//		
//		//AgreementLimitUVModel agreementLimitUVModels = agreementLimitService.getDetail(agreementSysSeq);
//		
//		
//		InternalLimitUVModel internalLimitUVModel = new InternalLimitUVModel();
//		if(parentRecDto == null) {
//			
//			internalLimitUVModel.setAgreementSysSeq(agreementSysSeq);
////			if (agreementLimitUVModels.getAgreementAmountCV() != null )
////			{
////				externalLimitUVModel.setAllocationAmt(agreementLimitUVModels.getAgreementAmount());
////				externalLimitUVModel.setAllocationAmtCV(agreementLimitUVModels.getAgreementAmountCV());
////			}
////			else
////			{
////			
////			}
//			internalLimitUVModel.setAllocationAmt(new BigDecimal(2000));
//			internalLimitUVModel.setAllocationAmtCV(new BigDecimal(2000));
//			internalLimitUVModel.setBlockAmtCV(new BigDecimal(0));
//			internalLimitUVModel.setSubmitAmtCV(new BigDecimal(0));
//			internalLimitUVModel.setUtilizeAmtCV(new BigDecimal(0));			
//			internalLimitUVModel.setCode("LT");
//			internalLimitUVModel.setCodeValue("INTERNALSB");
//			internalLimitUVModel.setCodeValueDesc("FACILITY AGREEMENT LIMIT (EXTERNAL)");
//			internalLimitUVModel.setCodeValueSysSeq("23");
//			internalLimitUVModel.setHierarchy(1);
//			internalLimitUVModel.setLimitKey("INTERNALSB");
//			internalLimitUVModel.setLimitName("INTERNALSB");
//			internalLimitUVModel.setLimitState(1);
//			internalLimitUVModel.setLmtEntity(1);
//			internalLimitUVModel.setParentSysSeq(null);
//			internalLimitUVModel.setStatus(10);
//			internalLimitUVModel.setUwSysSeq(null);
//			internalLimitUVModel.setVersionNo(1);
//			
//			ReturnModel = super.add(internalLimitUVModel);
//			return ReturnModel.getSysSeq();
//			}
//		else
//			return parentRecDto.getSysSeq();
//		
//		
//		
//	}
//	
	
	//@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public long addExternalLimitIfNotExists(Long agreementSysSeq) {
		ParentRecDto parentRecDto = internalLimitUVRepository.chkParent(agreementSysSeq);
		InternalLimitUVModel ReturnModel = new InternalLimitUVModel();

		
		//AgreementLimitUVModel agreementLimitUVModels = agreementLimitService.getDetail(agreementSysSeq);
		
		
		InternalLimitUVModel internalLimitUVModel = new InternalLimitUVModel();
		if(parentRecDto == null) {
			
			internalLimitUVModel.setAgreementSysSeq(agreementSysSeq);
//			if (agreementLimitUVModels.getAgreementAmountCV() != null )
//			{
//				externalLimitUVModel.setAllocationAmt(agreementLimitUVModels.getAgreementAmount());
//				externalLimitUVModel.setAllocationAmtCV(agreementLimitUVModels.getAgreementAmountCV());
//			}
//			else
//			{
//			
//			}
			internalLimitUVModel.setAllocationAmt(new BigDecimal(2000));
			internalLimitUVModel.setAllocationAmtCV(new BigDecimal(2000));
			internalLimitUVModel.setBlockAmtCV(new BigDecimal(0));
			internalLimitUVModel.setSubmitAmtCV(new BigDecimal(0));
			internalLimitUVModel.setUtilizeAmtCV(new BigDecimal(0));			
		    internalLimitUVModel.setCode("LT");
		    internalLimitUVModel.setCodeValue("INTERNALSB");
		    internalLimitUVModel.setCodeValueDesc("INTERNAL AGREEMENT LIMIT");
		    internalLimitUVModel.setCodeValueSysSeq("24");
		    internalLimitUVModel.setHierarchy(1);
		    internalLimitUVModel.setLimitKey("INTERNALSB");
		    internalLimitUVModel.setLimitName("INTERNALSB");
			internalLimitUVModel.setLimitState(1);
			internalLimitUVModel.setLmtEntity(1);
			internalLimitUVModel.setParentSysSeq(null);
			internalLimitUVModel.setStatus(10);
			internalLimitUVModel.setUwSysSeq(null);
			internalLimitUVModel.setVersionNo(1);
			
			ReturnModel = super.add(internalLimitUVModel);
			return ReturnModel.getSysSeq();
			}
		else
			return parentRecDto.getSysSeq();
	}
	
	
	
	public long addExternalLimitIfNotExists(Long agreementSysSeq,BigDecimal globalAllocAmt, BigDecimal globalAllocAmtCV) {
		ParentRecDto parentRecDto = internalLimitUVRepository.chkParent(agreementSysSeq);
		InternalLimitUVModel ReturnModel = new InternalLimitUVModel();

		
		//AgreementLimitUVModel agreementLimitUVModels = agreementLimitService.getDetail(agreementSysSeq);
		
		
		InternalLimitUVModel internalLimitUVModel = new InternalLimitUVModel();
		if(parentRecDto == null) {
			
			internalLimitUVModel.setAgreementSysSeq(agreementSysSeq);

			internalLimitUVModel.setAllocationAmt(globalAllocAmt);
			internalLimitUVModel.setAllocationAmtCV(globalAllocAmtCV);
			internalLimitUVModel.setBlockAmtCV(new BigDecimal(0));
			internalLimitUVModel.setSubmitAmtCV(new BigDecimal(0));
			internalLimitUVModel.setUtilizeAmtCV(new BigDecimal(0));			
			internalLimitUVModel.setCode("LT");
			internalLimitUVModel.setCodeValue("INTERNALSB");
			internalLimitUVModel.setCodeValueDesc("INTERNAL AGREEMENT LIMIT");
			internalLimitUVModel.setCodeValueSysSeq("24");
			internalLimitUVModel.setHierarchy(1);
			internalLimitUVModel.setLimitKey("INTERNALSB");
			internalLimitUVModel.setLimitName("INTERNALSB");
			internalLimitUVModel.setLimitState(1);
			internalLimitUVModel.setLmtEntity(1);
			internalLimitUVModel.setParentSysSeq(null);
			internalLimitUVModel.setStatus(10);
			internalLimitUVModel.setUwSysSeq(null);
			internalLimitUVModel.setVersionNo(1);
			
			ReturnModel = super.add(internalLimitUVModel);
			return ReturnModel.getSysSeq();
			}
		else
			return parentRecDto.getSysSeq();
		
		
		
	}
	
	public InternalLimitUVModel updateParentStatus(long pvlsysSeq, int pviversionNo, EnmSysTask pveTaskId, EnmSysStatus pvestatusId) {

		statusID = pvestatusId;
		taskID = pveTaskId;
		InternalLimitUVModel tretModel = null;
		
		AgreementLimitUVModel tmodelObject = agreementLimitUVRepository.findById(pvlsysSeq).orElse(null);
		if (tmodelObject != null) {
			if (pviversionNo == tmodelObject.getVersionNo()) {
				if (this.statusID.getStatusId() != 10) {
					tmodelObject.setStatus(20);
					tmodelObject.setVersionNo(tmodelObject.getVersionNo() + 1);
				}
			} else {
				throw new CorrCustomException("generic.ConcurrencyException", null);
			}
			tmodelObject = agreementLimitUVRepository.save(tmodelObject);
		}
		
		createSetupLog(pvlsysSeq);
//		  tableID = null; 
		taskID = null;
		secondaryTaskID = null;

		return tretModel;
	}
		
		@Transactional(propagation = Propagation.NOT_SUPPORTED)
		public List<CounterPartyLookupForCBLimitDto> getCBUnderwriterLookupForExternalLimit(Long agreementSysSeq,Pageable pageable) {

			return internalLimitUVRepository.cbUnderwriterLookupForExternalLimit(agreementSysSeq,pageable);
		}
		
		@Transactional(propagation = Propagation.NOT_SUPPORTED)
		public List<CounterPartyLookupForCBLimitDto> getCBUnderwriterLookupForInternalLimit(Long agreementSysSeq,Pageable pageable) {

			return internalLimitUVRepository.cbUnderwriterLookupForInternalLimit(agreementSysSeq,pageable);
		}
		

	}




