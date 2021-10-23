package com.corrtec.core.limits.agreementlimitsetup.agreementlimit;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetUVService;
import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionUVService;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVService;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitUVService;
import com.corrtec.core.limits.agreementlimitsetup.internallimit.InternalLimitUVModel;
import com.corrtec.core.limits.base.LimitBaseService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.CtryLimitSysSeqDto;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation.ReservationSumDto;
import com.corrtec.corrrisk.distribution.DistributionComputations;
import com.corrtec.corrrisk.distribution.daa.agr.AgreementLimitDetailDto;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.ChildRecDto;
/**
 * @author M. ALI
 *
 */
@Service
public class AgreementLimitService extends LimitBaseService<AgreementLimitUVModel, AgreementLimitModel> {

	@Autowired
	AgreementLimitUVRepository agreementLimitUVRepository;
	AgreementLimitRepository agreementLimitRepository;
	AgreementLimitMapper agreementLimitMapper;
	ExternalLimitUVService externalLimitUVService;
	InternalLimitUVService internalLimitUVService;
	ContingentConditionSetUVService contingentCondSetUVService; 
	ContingentConditionUVService contingentCondUVService;
	
	private DistributionComputations distComputations ;
	
	
	
	@Autowired
	public AgreementLimitService(AgreementLimitUVRepository agreementLimitUVRepository,
			AgreementLimitRepository agreementLimitRepository,
			AgreementLimitMapper agreementLimitMapper,
			ExternalLimitUVService externalLimitUVService, InternalLimitUVService internalLimitUVService, @Qualifier("limitLogService") ILoggerService logger,
			DistributionComputations distComputations, 
			ContingentConditionSetUVService contingentCondSetUVService, ContingentConditionUVService contingentCondUVService) {
		
		super(agreementLimitUVRepository, agreementLimitRepository, logger);
		
		this.agreementLimitUVRepository = agreementLimitUVRepository;
		this.agreementLimitRepository = agreementLimitRepository;
		this.agreementLimitMapper = agreementLimitMapper;
		this.externalLimitUVService = externalLimitUVService;
		this.internalLimitUVService = internalLimitUVService;
		this.distComputations = distComputations;
		this.contingentCondSetUVService = contingentCondSetUVService;
		this.contingentCondUVService = contingentCondUVService; 
		
		this.tableID = EnmSysTable.AGREEMENT_LIMIT; // Setting base class's TableID / ModuleID for audit logging

	}
	
	
	
	@Override
	public long getSysSeq(AgreementLimitUVModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(AgreementLimitUVModel objModel, int s) {
		objModel.setStatus(s);
		
	}

	@Override
	public int getStatus(AgreementLimitUVModel objModel) {
		return objModel.getStatus();
	}

	@Override
	public int getVersionNo(AgreementLimitUVModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(AgreementLimitUVModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	@Override
	public void incrementVersionOfUnverifiedModel(AgreementLimitUVModel unverifiedModel) {
		unverifiedModel.setVersionNo(unverifiedModel.getVersionNo() + 1);
	}

	@Override
	public void incrementVersionOfVerifiedModel(AgreementLimitModel verifiedModel) {
		verifiedModel.setVersionNo(verifiedModel.getVersionNo() + 1);
	}

	@Override
	public void setStatusOfVerifiedModel(AgreementLimitModel objModel, int status) {
		objModel.setStatus(status);
	}

	@Override
	public Long getSysSeqOfVerifiedModel(AgreementLimitModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public AgreementLimitModel mapUnverifiedModelToVerifiedModel(AgreementLimitUVModel unverifiedModel) {
		return agreementLimitMapper.agreementLimitUVModelToAgreementLimitModel(unverifiedModel);
	}

	@Override
	public AgreementLimitUVModel mapVerifiedModelToUnverifiedModel(AgreementLimitModel verifiedModel) {
		return agreementLimitMapper.agreementLimitModelToAgreementLimitUVModel(verifiedModel);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public AgreementLimitUVModel update(long id, AgreementLimitUVModel objModel) {

		secondaryTaskID =  EnmSysTask.MODIFY;
		AgreementLimitUVModel agreementLimitUVModel = super.update(id, objModel);
		System.out.println("---------------------------------------------------------------------");
		System.out.println(objModel.getGlobalInternalAmount());
		System.out.println(objModel.getGlobalInternalAmountCV());
		System.out.println(objModel.getSysSeq());
		agreementLimitRepository.updateInternalLimitUV(objModel.getGlobalInternalAmount(), objModel.getGlobalInternalAmountCV(), objModel.getSysSeq());
		
		System.out.println("---------------------------------------------------------------------");
		System.out.println(objModel.getAgreementAmount());
		System.out.println(objModel.getAgreementAmountCV());
		System.out.println(objModel.getSysSeq());
	
		agreementLimitRepository.updateExternalLimitUV(objModel.getAgreementAmount(), objModel.getAgreementAmountCV(), objModel.getSysSeq());
		
		
		return agreementLimitUVModel;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public AgreementLimitUVModel add(AgreementLimitUVModel objModel) {
		secondaryTaskID = EnmSysTask.ADD;
		objModel.setStatus(10);
		System.out.println("---------------------------------------------------------------------");
		System.out.println("AGR-CCY: " + objModel.getAgreementCcy());
		System.out.println("AGR-CCY: " + objModel.getMinExposureCcy());
		
		

		AgreementLimitUVModel agreementLimitUVModel =  super.add(objModel);
		System.out.println("RECORD ADDED: " + agreementLimitUVModel.getSysSeq());
		addExternalLimitIfNotExists(agreementLimitUVModel.getSysSeq(),objModel.getAgreementAmount(),objModel.getAgreementAmountCV());
		addInternalLimitIfNotExists(agreementLimitUVModel.getSysSeq(),objModel.getGlobalInternalAmount(),objModel.getGlobalInternalAmountCV());
		
		return agreementLimitUVModel;
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public void delete(long pvlsysSeq, int pviversionNo) {
		
		secondaryTaskID = EnmSysTask.DELETE;
		super.delete(pvlsysSeq, pviversionNo + 1);
		
//		super.delete(pvlsysSeq, pviversionNo);
		
		if(agreementLimitRepository.existsById(pvlsysSeq)) {
			agreementLimitRepository.deleteById(pvlsysSeq);
		}

	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long revertChanges(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.REVERT_CHANGES;
		return super.revertChanges(sysSeq, versionNo);
	}

	@Override
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
		secondaryTaskID = EnmSysTask.VERIFY;
		
		System.out.println("---------------------------------------------------------------------");
		System.out.println("AGR-SYSSEQ: " + sysSeq);
		System.out.println("AGR-VERSOIN: " + versionNo);

		Long returnedSysSeq = super.verifyWithRevertChangesConsideration(sysSeq, versionNo);
		
		//Invoking private methods to copy U model data into V model (for EXT, INT, CS, AND Condition models)
		verifyExternalLimit(sysSeq);
		verifyInternalLimit(sysSeq);
		verifyConditionSets(sysSeq);
		verifyConditions(sysSeq);
		
		return returnedSysSeq;

	}

	private void verifyExternalLimit(long agreementSysSeq) {	
		List<ChildRecDto> childRecDtos;
		childRecDtos = agreementLimitRepository
				.getExternalLimit(agreementSysSeq);
		System.out.println("ExternalLimitDtos-------------->>>>>>>>" + childRecDtos);

		childRecDtos.stream().forEach(externalLimit -> {
			externalLimitUVService.verifyWithRevertChangesConsideration(externalLimit.getChildRecSysSeq(),externalLimit.getVersionNo());
		});
		
	}
	
	private void verifyInternalLimit(long agreementSysSeq) {
		List<ChildRecDto> childRecDtos;
		childRecDtos = agreementLimitRepository
		.getInternalLimit(agreementSysSeq);
		System.out.println("InternalLimitDtos-------------->>>>>>>>" + childRecDtos);

		
		childRecDtos.stream().forEach(internalLimit -> {
			internalLimitUVService.verifyWithRevertChangesConsideration(internalLimit.getChildRecSysSeq(),internalLimit.getVersionNo());
		});
		
	}	

	private void verifyConditionSets(long agreementSysSeq) {	
		
		List<ChildRecDto> childRecDtos;
		childRecDtos = agreementLimitRepository.getConditionSets(agreementSysSeq);
				
		System.out.println("ConditionSetsDto-------------->>>>>>>>" + childRecDtos);

		childRecDtos.stream().forEach(conditionSet -> {
			contingentCondSetUVService.verifyWithRevertChangesConsideration(conditionSet.getChildRecSysSeq(),conditionSet.getVersionNo());
		});
		
	}
	
	private void verifyConditions(long agreementSysSeq) {	
		
		List<ChildRecDto> childRecDtos;
		childRecDtos = agreementLimitRepository.getConditions(agreementSysSeq);
				
		System.out.println("ConditionsDto-------------->>>>>>>>" + childRecDtos);

		childRecDtos.stream().forEach(condition -> {
			contingentCondUVService.verifyWithRevertChangesConsideration(condition.getChildRecSysSeq(),condition.getVersionNo());
		});
		
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	/*COMMENTED OUT OLD
	public Page<AgreementLimitGridDto> getAgreementLimitGrid(Pageable pageable) {
		Page<AgreementLimitGridDto> modelObjects = agreementLimitRepository.getAgreementLimitGrid(pageable);
		return modelObjects;
	}
	*/
/*NEW METHOD*/
	public Page<AgreementLimitGridDTONative> getAgreementLimitGrid(Pageable pageable) {
		Page<AgreementLimitGridDTONative> modelObjects = agreementLimitRepository.getAgreementLimitGrid(pageable);
		return modelObjects;
	}

	public void addExternalLimitIfNotExists(Long agreementSysSeq, BigDecimal allocationAmt,BigDecimal sllocationAmtCV ) {

		

		    ExternalLimitUVModel externalLimitUVModel = new ExternalLimitUVModel();
		    
		    externalLimitUVModel.setAgreementSysSeq(agreementSysSeq);
		    externalLimitUVModel.setAllocationAmt(allocationAmt);
		    externalLimitUVModel.setAllocationAmtCV(sllocationAmtCV);
		    externalLimitUVModel.setBlockAmtCV(new BigDecimal(0));
		    externalLimitUVModel.setSubmitAmtCV(new BigDecimal(0));
		    externalLimitUVModel.setUtilizeAmtCV(new BigDecimal(0));			
		    externalLimitUVModel.setCode("LT");
		    externalLimitUVModel.setCodeValue("EXTERNALSB");
		    externalLimitUVModel.setCodeValueDesc("FACILITY AGREEMENT LIMIT (EXTERNAL)");
		    externalLimitUVModel.setCodeValueSysSeq("23");
		    externalLimitUVModel.setHierarchy(1);
		    externalLimitUVModel.setLimitKey("EXTERNALSB");
		    externalLimitUVModel.setLimitName("EXTERNALSB");
		    externalLimitUVModel.setLimitState(1);
		    externalLimitUVModel.setLmtEntity(1);
		    externalLimitUVModel.setParentSysSeq(null);
		    externalLimitUVModel.setStatus(10);
		    externalLimitUVModel.setUwSysSeq(null);
		    externalLimitUVModel.setVersionNo(1);
			
			System.out.println("--------calling add method-------------------------------------------------------------");
			externalLimitUVModel = externalLimitUVService.add(externalLimitUVModel,0);
	
		
	}
	
	
	public void addInternalLimitIfNotExists(Long agreementSysSeq, BigDecimal allocationAmt,BigDecimal sllocationAmtCV ) {

		

	    InternalLimitUVModel internalLimitUVModel = new InternalLimitUVModel();
	    
	    internalLimitUVModel.setAgreementSysSeq(agreementSysSeq);
	    internalLimitUVModel.setAllocationAmt(allocationAmt);
	    internalLimitUVModel.setAllocationAmtCV(sllocationAmtCV);
	    internalLimitUVModel.setBlockAmtCV(new BigDecimal(0));
	    internalLimitUVModel.setSubmitAmtCV(new BigDecimal(0));
	    internalLimitUVModel.setUtilizeAmtCV(new BigDecimal(0));			
	    internalLimitUVModel.setCode("LT");
	    internalLimitUVModel.setCodeValue("INTERNALSB");
	    internalLimitUVModel.setCodeValueDesc("FINTERNAL AGREEMENT LIMIT");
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
		
		System.out.println("--------calling add method-------------------------------------------------------------");
		internalLimitUVModel = internalLimitUVService.add(internalLimitUVModel,0);

	
}
	
	
	
	public List<AgreementLimitDetailDto> getAgrLimitDetailForDAA(long agrLimitSysSeq, long uwSysSeq, long leSysSeq) {
		
		return agreementLimitRepository.getAgrLimitDetailForDAA(agrLimitSysSeq, uwSysSeq, leSysSeq);
	}

	
	public Page<AgreementLimitLookupDto> getAgreementLimitLookUp(Pageable pageable) {
		return agreementLimitRepository.getAgreementLimitLookUp(pageable);
	}
	
	public boolean isLimitMasterExists(Long sysSeq) {
		return agreementLimitUVRepository.existsById(sysSeq);
	}

	public Iterable<AgreementLimitModel> getAgreementLimitLookUp(long dealSysSeq, int dealTypeSysSeq) {
		
		Iterable<AgreementLimitModel> agrLmtModel =  distComputations.getAgreementForDistributionLookup(dealSysSeq, dealTypeSysSeq);
		return agrLmtModel;
		
		
	}
}
