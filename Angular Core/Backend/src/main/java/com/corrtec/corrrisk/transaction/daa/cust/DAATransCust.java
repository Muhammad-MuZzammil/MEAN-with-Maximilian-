package com.corrtec.corrrisk.transaction.daa.cust;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.cblimit.CBLimitService;
import com.corrtec.core.limits.cblimit.CBLimitUVModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailService;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVService;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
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

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransCust extends DAADealActor<DAATransCustModel, DAATransCustDetailModel, DAATransCustExposureModel> {

	private CBLimitDetailService cbLimitDetailService;
	private CBLimitService cbLimitService;
	private DAATransCustMapper daaTransCustMapper;
	private CBLimitDetailUVService cbLimitDetailUVService;
	private BlockTransExposure blockTransExposure;
	private DAATransCustRepository daaTransCustRepository;
	private DAATransCustDetailRepository daaTransCustDetailRepository;
	private DAATransCustDetailOptionalRepository daaTransCustDetailOptionalRepository;
	private DAATransCustExposureRepository daaTransCustExposureRepository;
	private CounterPartyService counterPartyService; 

	@Autowired
	public DAATransCust(CBLimitService cbLimitService, DAATransCustRepository daaTransCustRepository,
			DAATransCustDetailRepository daaTransCustDetailRepository,
			DAATransCustExposureRepository daaTransCustExposureRepository,
			DAADealActorRepository daaDealActorRepository, CBLimitDetailService cbLimitDetailService,
			DAATransCustMapper daaTransCustMapper, SysLimitCategoryService sysLimitCategoryService,
			CBLimitDetailUVService cbLimitDetailUVService, BlockTransExposure blockTransExposure,
			DAATransCustDetailOptionalRepository daaTransCustDetailOptionalRepository, CounterPartyService counterPartyService) {

		super(daaTransCustRepository, daaTransCustDetailRepository, daaTransCustExposureRepository,
				daaDealActorRepository, sysLimitCategoryService);

		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransCustMapper = daaTransCustMapper;
		this.cbLimitService = cbLimitService;
		this.cbLimitDetailUVService = cbLimitDetailUVService;
		this.blockTransExposure = blockTransExposure;
		this.daaTransCustRepository = daaTransCustRepository;
		this.daaTransCustDetailRepository = daaTransCustDetailRepository;
		this.daaTransCustExposureRepository = daaTransCustExposureRepository;
		this.daaTransCustDetailOptionalRepository = daaTransCustDetailOptionalRepository;
		this.counterPartyService = counterPartyService;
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
	public DAATransCustModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAATransCustModel daaTransCustModel = new DAATransCustModel();
		daaTransCustModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransCustModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransCustModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransCustModel.setGuarSysSeq(daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarSysSeq() : null);
		daaTransCustModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransCustModel.setCbSysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));

		return daaTransCustModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransCustModel custRow) {

		DAATransCustDetailModel custDetailRow = new DAATransCustDetailModel();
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

		custRow.addCustDetailRow(custDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransCustModel custRow) {

		DAATransCustDetailOptionalModel custDetailOptionalRow = new DAATransCustDetailOptionalModel();

		custDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		custDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		custDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		custDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		custDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		custRow.addCustDetailOptionalRow(custDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransCustModel custRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmt()
				: daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmtCV()
				: daaDealInfoDto.getDealBalanceAmtCV();

		custRow.getDaaTransCustDetailModel().stream()
				// .filter(detail ->
				// detail.getCbLimitDetailSysSeq().equals(detail.getPrntCBLimitDetailSysSeq()))
				.filter(detail -> detail.getCode().equalsIgnoreCase("LT")).forEach(ltRow -> {

					DAATransCustExposureModel custExposureRow = new DAATransCustExposureModel();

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
					custExposureRow = blockTransExposure.BlockCustExposure(custExposureRow, daaDealInfoDto);

				});

	}
	
	public List<DAATransCustExposureModel> findAllByDealSysSeq(long transId){
		return daaTransCustExposureRepository.findAllByDealSysSeq(transId);
	}
	
	public List<DAATransCustExposureModel> updateDAATransCustExposureByCcy(List<DAATransCustExposureModel> daaCustExp,BigDecimal avgRate) {
		
		daaCustExp.forEach(t->{

					t.setGrossExposureAmtCV(t.getGrossExposureAmt().divide(avgRate,5, RoundingMode.HALF_UP) );
					t.setNetExposureAmtCV(t.getNetExposureAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					
					t.setApprovedDistEffectsAmtCV(t.getAppDistEffectAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setUnapprovedDistEffectsAmtCV(t.getUnAppDistEffectAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					
					t.setBlockedAmtCV(t.getBlockedAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setUtilizedAmtCV(t.getUtilizedAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setMitigatedAmtCV(t.getMitigationAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setSubmittedAmtCV(t.getSubmittedAmt().divide(avgRate,5, RoundingMode.HALF_UP));

				});
		
		return daaCustExp;

	}
	
	public List<DAATransCustExposureModel> saveTransCustExposures(List<DAATransCustExposureModel> lstDAATransCustExposure) {
		return 	daaTransCustExposureRepository.saveAll(lstDAATransCustExposure);
	}
	
	
	

	@Override
	public long getActorTypeSysSeq(DAATransCustModel custRow) {

		return custRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransCustModel custRow) {

		return custRow.getCbSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransCustModel custRow) {
		return custRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransCustMapper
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
			daaTransCustExposureRepository.deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeq(
					daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransCustDetailRepository.deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeq(
					daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransCustDetailOptionalRepository.deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeq(
					daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransCustRepository.deleteByDealSysSeqAndGuarSysSeq(daaDealInfoDto.getDealSysSeq(),
					daaDealInfoDto.getGuarSysSeq());

		} else {
			daaTransCustExposureRepository.deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeqIsNull(
					daaDealInfoDto.getDealSysSeq());
			daaTransCustDetailRepository.deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeqIsNull(
					daaDealInfoDto.getDealSysSeq());
			daaTransCustDetailOptionalRepository
					.deleteByDaaTransCustModelDealSysSeqAndDaaTransCustModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());
			daaTransCustRepository.deleteByDealSysSeqAndGuarSysSeqIsNull(daaDealInfoDto.getDealSysSeq());
		}
	}
	
	
	public void deleteAllCustDAAByTransSysSeq(Long pvlTransSysSeq) {
		daaTransCustExposureRepository.deleteByDaaTransCustModelDealSysSeq(pvlTransSysSeq);
		daaTransCustDetailRepository.deleteByDaaTransCustModelDealSysSeq(pvlTransSysSeq);
		daaTransCustDetailOptionalRepository.deleteByDaaTransCustModelDealSysSeq(pvlTransSysSeq);
		daaTransCustRepository.deleteByDealSysSeq(pvlTransSysSeq);
	
	}
	
	

	@Override
	public String getActorCode(Long actorSysSeq) {
		return counterPartyService.getCBName(actorSysSeq);
	}
	
	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}
	
	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		
	}

}
