package com.corrtec.corrrisk.distribution.daa.cust;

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
import com.corrtec.core.setup.counterparty.CounterPartyService;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.daa.common.DAAApplicableLimitHierarchyDto;
import com.corrtec.corrrisk.daa.common.DAADealActor;
import com.corrtec.corrrisk.daa.common.DAADealActorRepository;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distamend.daa.cust.DAATransDistributionAmendCustExposureModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryDetailModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistributionCust extends
		DAADealActor<DAATransDistributionCustModel, DAATransDistributionCustDetailModel, DAATransDistributionCustExposureModel> {

	private CBLimitDetailService cbLimitDetailService;
	private CBLimitService cbLimitService;
	private DAATransDistributionCustMapper daaTransDistributionCustMapper;
	private CBLimitDetailUVService cbLimitDetailUVService;
	private DAATransDistributionCustRepository daaTransDistributionCustRepository;
	private DAATransDistributionCustDetailRepository daaTransDistributionCustDetailRepository;
	private DAATransDistributionCustDetailOptionalRepository daaTransDistributionCustDetailOptionalRepository;
	private DAATransDistributionCustExposureRepository daaTransDistributionCustExposureRepository;
	private CounterPartyService counterPartyService;

	@Autowired
	public DAATransDistributionCust(CBLimitService cbLimitService,
			DAATransDistributionCustRepository daaTransDistributionCustRepository,
			DAATransDistributionCustDetailRepository daaTransDistributionCustDetailRepository,
			DAATransDistributionCustExposureRepository daaTransDistributionCustExposureRepository,
			DAADealActorRepository daaDealActorRepository, CBLimitDetailService cbLimitDetailService,
			DAATransDistributionCustMapper daaTransDistributionCustMapper,
			SysLimitCategoryService sysLimitCategoryService, CBLimitDetailUVService cbLimitDetailUVService,
			DAATransDistributionCustDetailOptionalRepository daaTransDistributionCustDetailOptionalRepository, CounterPartyService counterPartyService) {

		super(daaTransDistributionCustRepository, daaTransDistributionCustDetailRepository,
				daaTransDistributionCustExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransDistributionCustMapper = daaTransDistributionCustMapper;
		this.cbLimitService = cbLimitService;
		this.cbLimitDetailUVService = cbLimitDetailUVService;
		this.daaTransDistributionCustRepository = daaTransDistributionCustRepository;
		this.daaTransDistributionCustDetailRepository = daaTransDistributionCustDetailRepository;
		this.daaTransDistributionCustExposureRepository = daaTransDistributionCustExposureRepository;
		this.daaTransDistributionCustDetailOptionalRepository = daaTransDistributionCustDetailOptionalRepository;
		this.counterPartyService=counterPartyService;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCustomer(daaDealInfoDto.getActors(), daaDealInfoDto);
	}

	@Override
	public DAATransDistributionCustModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransDistributionCustModel daaTransDistributionCustModel = new DAATransDistributionCustModel();
		daaTransDistributionCustModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransDistributionCustModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransDistributionCustModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCustModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransDistributionCustModel
				.setCbSysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransDistributionCustModel.setUwSysSeq(daaDealInfoDto.getUwSysSeq());

		return daaTransDistributionCustModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransDistributionCustModel custRow) {

		DAATransDistributionCustDetailModel custDetailRow = new DAATransDistributionCustDetailModel();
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
			DAATransDistributionCustModel daaRow) {

		DAATransDistributionCustDetailOptionalModel daaDetailOptionalRow = new DAATransDistributionCustDetailOptionalModel();

		daaDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		daaDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		daaDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		daaDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		daaDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		daaRow.addCustDetailOptionalRow(daaDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransDistributionCustModel custRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		custRow.getDaaTransDistributionCustDetailModel().stream()
				.filter(detail -> detail.getCbLimitDetailSysSeq().equals(detail.getPrntCBLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransDistributionCustExposureModel custExposureRow = new DAATransDistributionCustExposureModel();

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
				});

	}

	@Override
	public long getActorTypeSysSeq(DAATransDistributionCustModel custRow) {

		return custRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransDistributionCustModel custRow) {

		return custRow.getCbSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransDistributionCustModel custRow) {
		return custRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransDistributionCustMapper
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
		daaTransDistributionCustExposureRepository
				.deleteByDaaTransDistributionCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCustDetailRepository
				.deleteByDaaTransDistributionCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCustDetailOptionalRepository
				.deleteByDaaTransDistributionCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCustRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}
	
	@Override
	public String getActorCode(Long actorSysSeq) {
		return counterPartyService.getCBName(actorSysSeq);
	}


	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}
	
	
	public List<DAATransDistributionCustExposureModel> findAllByDealSysSeq(long distId){
		return daaTransDistributionCustExposureRepository.findAllByDealSysSeq(distId);
	}	



	public List<DAATransDistributionCustExposureModel> updateDAAExposureByCcy(List<DAATransDistributionCustExposureModel> daaCustExp,BigDecimal avgRate) {
	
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

	public List<DAATransDistributionCustExposureModel> saveExposures(List<DAATransDistributionCustExposureModel> lstDAADistCustExposure) {
		return 	daaTransDistributionCustExposureRepository.saveAll(lstDAADistCustExposure);
	}

	
	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		
	}

}
