package com.corrtec.corrrisk.transactionamendment.daa.cust;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.limits.cblimit.CBLimitService;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVService;
import com.corrtec.core.setup.counterparty.CounterPartyService;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.daa.common.DAAApplicableLimitHierarchyDto;
import com.corrtec.corrrisk.daa.common.DAADealActor;
import com.corrtec.corrrisk.daa.common.DAADealActorRepository;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.transaction.blockexposure.BlockTransExposure;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureRepository;
import com.corrtec.corrrisk.transactionamendment.blockexposure.BlockTransAmendExposure;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransAmendCust
		extends DAADealActor<DAATransAmendCustModel, DAATransAmendCustDetailModel, DAATransAmendCustExposureModel> {

	private CBLimitDetailService cbLimitDetailService;
	private CBLimitService cbLimitService;
	private DAATransAmendCustMapper daaTransAmendCustMapper;
	private CBLimitDetailUVService cbLimitDetailUVService;
	private BlockTransAmendExposure blockTransAmendExposure;
	private DAATransAmendCustRepository daaTransCustRepository;
	private DAATransAmendCustDetailRepository daaTransAmendCustDetailRepository;
	private DAATransAmendCustDetailOptionalRepository daaTransAmendCustDetailOptionalRepository;
	private DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository;
	private CounterPartyService counterPartyService; 
	private DAATransCustExposureRepository daaTransCustExposureRepository;

	@Autowired
	public DAATransAmendCust(CBLimitService cbLimitService, DAATransAmendCustRepository daaTransAmendCustRepository,
			DAATransAmendCustDetailRepository daaTransAmendCustDetailRepository,
			DAATransAmendCustExposureRepository daaTransAmendCustExposureRepository,
			DAADealActorRepository daaDealActorRepository, CBLimitDetailService cbLimitDetailService,
			DAATransAmendCustMapper daaTransAmendCustMapper, SysLimitCategoryService sysLimitCategoryService,
			CBLimitDetailUVService cbLimitDetailUVService, BlockTransAmendExposure blockTransAmendExposure,
			DAATransAmendCustDetailOptionalRepository daaTransAmendCustDetailOptionalRepository, CounterPartyService counterPartyService,
			DAATransCustExposureRepository daaTransCustExposureRepository) {

		super(daaTransAmendCustRepository, daaTransAmendCustDetailRepository, daaTransAmendCustExposureRepository,
				daaDealActorRepository, sysLimitCategoryService);

		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransAmendCustMapper = daaTransAmendCustMapper;
		this.cbLimitService = cbLimitService;
		this.cbLimitDetailUVService = cbLimitDetailUVService;
		this.blockTransAmendExposure = blockTransAmendExposure;
		this.daaTransCustRepository = daaTransAmendCustRepository;
		this.daaTransAmendCustDetailRepository = daaTransAmendCustDetailRepository;
		this.daaTransAmendCustExposureRepository = daaTransAmendCustExposureRepository;
		this.daaTransAmendCustDetailOptionalRepository = daaTransAmendCustDetailOptionalRepository;
		this.counterPartyService = counterPartyService;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		if (daaDealInfoDto.getIsGuarantor()) {
			return this.metaInfo.getActorsForGuarantorCustomer(daaDealInfoDto.getActors(), daaDealInfoDto);
		} else {
			return this.metaInfo.getActorsForCustomer(daaDealInfoDto.getActors(), daaDealInfoDto);
		}
	}

	@Override
	public DAATransAmendCustModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAATransAmendCustModel daaTransAmendCustModel = new DAATransAmendCustModel();
		daaTransAmendCustModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransAmendCustModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransAmendCustModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransAmendCustModel.setGuarSysSeq(daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarSysSeq() : null);
		daaTransAmendCustModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransAmendCustModel.setCbSysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransAmendCustModel.setParentDealSysSeq(daaDealInfoDto.getParentSysSeq());

		return daaTransAmendCustModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransAmendCustModel custRow) {

		DAATransAmendCustDetailModel custDetailRow = new DAATransAmendCustDetailModel();
		custDetailRow.setCbLimitDetailSysSeq(daaLimitDetailDto.getLimitDetailSysSeq());
		custDetailRow.setPrntCBLimitDetailSysSeq((daaLimitDetailDto.getCode().equals(EnumLimitEntity.LT.toString()))
				? daaLimitDetailDto.getLimitDetailSysSeq()
				: daaLimitDetailDto.getParentLimitDetailSysSeq());

		Long limitTypeSysSeq;

		int endindex = daaLimitDetailDto.getCodeValueSysSeq().indexOf(',') == -1
				? daaLimitDetailDto.getCodeValueSysSeq().length()
				: daaLimitDetailDto.getCodeValueSysSeq().indexOf(',');
		limitTypeSysSeq = Long.valueOf(daaLimitDetailDto.getCodeValueSysSeq().substring(0, endindex));

		custDetailRow.setLimitTypeSysSeq(limitTypeSysSeq);
		custDetailRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		custDetailRow.setCodeValueSysSeq(daaLimitDetailDto.getCodeValueSysSeq());
		custDetailRow.setCode(daaLimitDetailDto.getCode());
		custDetailRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_FALSE);
		custDetailRow.setIsLimitChange(GlobalConstants.BYTE_FALSE);
		
		custRow.addCustDetailRow(custDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransAmendCustModel custRow) {

		DAATransAmendCustDetailOptionalModel custDetailOptionalRow = new DAATransAmendCustDetailOptionalModel();

		custDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		custDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		custDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		custDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		custDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		custRow.addCustDetailOptionalRow(custDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransAmendCustModel custRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmt()
				: daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmtCV()
				: daaDealInfoDto.getDealBalanceAmtCV();

		custRow.getDaaTransAmendCustDetailModel().stream()
				// .filter(detail ->
				// detail.getCbLimitDetailSysSeq().equals(detail.getPrntCBLimitDetailSysSeq()))
				.filter(detail -> detail.getCode().equalsIgnoreCase("LT")).forEach(ltRow -> {

					DAATransAmendCustExposureModel custExposureRow = new DAATransAmendCustExposureModel();

					custExposureRow.setCbLimitDetailSysSeq(ltRow.getCbLimitDetailSysSeq());
					custExposureRow.setGrossExposureAmt(exposureAmt);
					custExposureRow.setGrossExposureAmtCV(exposureAmtCV);
					custExposureRow.setNetExposureAmt(exposureAmt);
					custExposureRow.setNetExposureAmtCV(exposureAmtCV);
					custExposureRow.setCummulativeExposureAmt(exposureAmt);
					custExposureRow.setCummulativeExposureAmtCV(exposureAmtCV);
					custExposureRow.setApprovedDistEffectsAmtCV(BigDecimal.ZERO);
					custExposureRow.setUnapprovedDistEffectsAmtCV(BigDecimal.ZERO);
					custExposureRow.setBlockedAmtCV(BigDecimal.ZERO);
					custExposureRow.setMitigatedAmtCV(BigDecimal.ZERO);
					custExposureRow.setUtilizedAmtCV(BigDecimal.ZERO);
					custExposureRow.setSubmittedAmtCV(BigDecimal.ZERO);
					custExposureRow.setIsGross(ltRow.getIsGross());
					custExposureRow.setLimitTypeSysSeq(ltRow.getLimitTypeSysSeq());
					custExposureRow.setSubmittedAmt(BigDecimal.ZERO);
					custExposureRow.setBlockedAmt(BigDecimal.ZERO);
					custExposureRow.setUtilizedAmt(BigDecimal.ZERO);
					custExposureRow.setMitigationAmt(BigDecimal.ZERO);
					custExposureRow.setAppDistEffectAmt(BigDecimal.ZERO);
					custExposureRow.setUnAppDistEffectAmt(BigDecimal.ZERO);
					custRow.addCustExposureRow(custExposureRow);
					custExposureRow = blockTransAmendExposure.BlockCustExposure(custExposureRow, daaDealInfoDto);

				});

	}

	@Override
	public long getActorTypeSysSeq(DAATransAmendCustModel custRow) {

		return custRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransAmendCustModel custRow) {

		return custRow.getCbSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransAmendCustModel custRow) {
		return custRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransAmendCustMapper
				.cbLimitDetailModelsToDAALimitDetailDtos(this.cbLimitDetailService
						.getCBLimitDetailByCBSysSeqAndLeSysSeq(actorSysSeq, daaDealInfoDto.getLegalEntitySysSeq()));

//		if (daaLimitDetailDto.isEmpty()) {
//			throw new CorrCustomException("daa.limitsAreNotDefinedForThisActor",
//					new String[] { String.valueOf(actorTypeSysSeq), String.valueOf(actorSysSeq) });
//		}

		return daaLimitDetailDto;
	}

	public boolean isLimitMasterExists(long cbSysSeq, DAADealInfoDto daaDealInfoDto) {

		return cbLimitService.isLimitMasterExists(cbSysSeq, daaDealInfoDto.getLegalEntitySysSeq());
	}

	public void autoCreateLimits(long cbSysSeq, DAADealInfoDto daaDealInfoDto) {

		long cbLimitMasterSysSeq = cbLimitService.autoCreateLimitMaster(cbSysSeq, daaDealInfoDto.getLegalEntitySysSeq(),
				daaDealInfoDto.getCuSysSeq());
		cbLimitDetailUVService.autocreateLimit(cbLimitMasterSysSeq);
		CBLimitUVModel cbLimitUVModel = cbLimitService.getDetail(cbLimitMasterSysSeq);
		cbLimitService.verifyWithRevertChangesConsideration(cbLimitMasterSysSeq, cbLimitUVModel.getVersionNo());
	}

	public EnumLimitCategory getLimitCategory() {
		return EnumLimitCategory.CustLimit;
	}

	public void deleteAllRows(DAADealInfoDto daaDealInfoDto) {
		if (daaDealInfoDto.getIsGuarantor()) {
			daaTransAmendCustExposureRepository
					.deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeq(
							daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransAmendCustDetailRepository
					.deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeq(
							daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransAmendCustDetailOptionalRepository
					.deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeq(
							daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransCustRepository.deleteByDealSysSeqAndGuarSysSeq(daaDealInfoDto.getDealSysSeq(),
					daaDealInfoDto.getGuarSysSeq());

		} else {
			daaTransAmendCustExposureRepository
					.deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());
			daaTransAmendCustDetailRepository
					.deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());
			daaTransAmendCustDetailOptionalRepository
					.deleteByDaaTransAmendCustModelDealSysSeqAndDaaTransAmendCustModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());
			daaTransCustRepository.deleteByDealSysSeqAndGuarSysSeqIsNull(daaDealInfoDto.getDealSysSeq());
		}
	}
	
	public void deleteAllCustDAAByTransAmendSysSeq(Long pvlTransAmendSyssSeq) {
		
		daaTransAmendCustExposureRepository.deleteByDaaTransAmendCustModelDealSysSeq(pvlTransAmendSyssSeq);
		daaTransAmendCustDetailRepository.deleteByDaaTransAmendCustModelDealSysSeq(pvlTransAmendSyssSeq);
		daaTransAmendCustDetailOptionalRepository.deleteByDaaTransAmendCustModelDealSysSeq(pvlTransAmendSyssSeq);
		daaTransCustRepository.deleteByDealSysSeq(pvlTransAmendSyssSeq);
	}
	
	
	

	@Override
	public String getActorCode(Long actorSysSeq) {
		return counterPartyService.getCBName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}

	public List<DAATransAmendCustExposureModel> findAllCustExpByDealSysSeq(long transAmendId) {
		return daaTransAmendCustExposureRepository.findAllCustExpByDealSysSeq(transAmendId);
	}

	public List<DAATransAmendCustExposureModel> findAllCustExpByPrntDealSysSeq(long prntDealSysSeq) {
		return daaTransAmendCustExposureRepository.findAllCustExpByDealSysSeqPrntDealSysSeq(prntDealSysSeq);
	}

	public List<DAATransAmendCustExposureModel> updateDAAExposureByCcy(List<DAATransAmendCustExposureModel> daaCustExp,
			BigDecimal avgRate) {

		daaCustExp.forEach(t -> {

			t.setGrossExposureAmtCV(t.getGrossExposureAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setNetExposureAmtCV(t.getNetExposureAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmt().divide(avgRate, 5, RoundingMode.HALF_UP));

			t.setApprovedDistEffectsAmtCV(t.getAppDistEffectAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setUnapprovedDistEffectsAmtCV(t.getUnAppDistEffectAmt().divide(avgRate, 5, RoundingMode.HALF_UP));

			t.setBlockedAmtCV(t.getBlockedAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setUtilizedAmtCV(t.getUtilizedAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setMitigatedAmtCV(t.getMitigationAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setSubmittedAmtCV(t.getSubmittedAmt().divide(avgRate, 5, RoundingMode.HALF_UP));

		});

		return daaCustExp;

	}

	public List<DAATransAmendCustExposureModel> saveExposures(
			List<DAATransAmendCustExposureModel> lstDAATransAmendCustExposure) {
		return daaTransAmendCustExposureRepository.saveAll(lstDAATransAmendCustExposure);
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		daaTransAmendCustDetailRepository.updateIsLimitChange(daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getParentSysSeq());
	}
	//SHD_A (DistEXP TAG)
	 public void updateDistEffectForTACust(DAADealInfoDto daaDealInfoDto){
		 System.out.println("inside updateDistEffectForTACust");
		 System.out.println("TASysSeq " + daaDealInfoDto.getDealSysSeq() );
		 System.out.println("TSysSeq " + daaDealInfoDto.getParentSysSeq() );
			List<DAATransAmendCustExposureModel> transAmendExpModel =   daaTransAmendCustExposureRepository.findAllCustExpByDealSysSeq(daaDealInfoDto.getDealSysSeq());
			 
		    List<DAATransCustExposureModel> transExpModel =  daaTransCustExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getParentSysSeq());
		     
		     
		    transAmendExpModel.forEach(t->{
		    	System.out.println(t.getCbLimitDetailSysSeq());
		    	List<DAATransCustExposureModel> xpRow = transExpModel.stream()
		    		.filter(x-> ( (x.getCbLimitDetailSysSeq()).equals(t.getCbLimitDetailSysSeq())))
		    		.collect(Collectors.toList());
		    	
		    	if(xpRow != null && xpRow.size() > 0) {
		    		System.out.println("inside xprow");
		    		t.setUnAppDistEffectAmt(xpRow.get(0).getUnAppDistEffectAmt());
		    		t.setUnapprovedDistEffectsAmtCV(xpRow.get(0).getUnapprovedDistEffectsAmtCV());
		    		
		    		t.setAppDistEffectAmt(xpRow.get(0).getAppDistEffectAmt());
		    		t.setApprovedDistEffectsAmtCV(xpRow.get(0).getApprovedDistEffectsAmtCV());
		    	
		    	}
		    	
		    });
		    	
		    transAmendExpModel=  blockTransAmendExposure.BlockCustExposure(transAmendExpModel,daaDealInfoDto);
		    this.saveExposures(transAmendExpModel);

		 }
	
	

}
