package com.corrtec.corrrisk.distribution.daa.agr;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitService;
import com.corrtec.core.setup.counterparty.CounterPartyService;
import com.corrtec.corrrisk.common.enums.EnumActorType;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.daa.common.DAAApplicableLimitHierarchyDto;
import com.corrtec.corrrisk.daa.common.DAADealActor;
import com.corrtec.corrrisk.daa.common.DAADealActorRepository;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distribution.daa.cust.DAATransDistributionCustExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistributionAgr extends
		DAADealActor<DAATransDistributionAgrModel, DAATransDistributionAgrDetailModel, DAATransDistributionAgrExposureModel> {

	private AgreementLimitService agreementLimitService;
	private DAATransDistributionAgrMapper daaTransDistributionAgrMapper;
	private DAATransDistributionAgrRepository daaTransDistributionAgrRepository;
	private DAATransDistributionAgrDetailRepository daaTransDistributionAgrDetailRepository;
	private DAATransDistributionAgrExposureRepository daaTransDistributionAgrExposureRepository;
	private CounterPartyService counterPartyService;

	@Autowired
	public DAATransDistributionAgr(AgreementLimitService agreementLimitService,
			DAATransDistributionAgrRepository daaTransDistributionAgrRepository,
			DAATransDistributionAgrDetailRepository daaTransDistributionAgrDetailRepository,
			DAATransDistributionAgrExposureRepository daaTransDistributionAgrExposureRepository,
			DAADealActorRepository daaDealActorRepository, DAATransDistributionAgrMapper daaTransDistributionAgrMapper,
			SysLimitCategoryService sysLimitCategoryService, CounterPartyService counterPartyService) {

		super(daaTransDistributionAgrRepository, daaTransDistributionAgrDetailRepository,
				daaTransDistributionAgrExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.agreementLimitService = agreementLimitService;
		this.daaTransDistributionAgrMapper = daaTransDistributionAgrMapper;
		this.daaTransDistributionAgrRepository = daaTransDistributionAgrRepository;
		this.daaTransDistributionAgrDetailRepository = daaTransDistributionAgrDetailRepository;
		this.daaTransDistributionAgrExposureRepository = daaTransDistributionAgrExposureRepository;
		this.counterPartyService=counterPartyService;

	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForAgreement(daaDealInfoDto);
	}

	@Override
	public DAATransDistributionAgrModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransDistributionAgrModel daaTransDistributionAgrModel = new DAATransDistributionAgrModel();
		daaTransDistributionAgrModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransDistributionAgrModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransDistributionAgrModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAgrModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransDistributionAgrModel
				.setUwSysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));

		return daaTransDistributionAgrModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransDistributionAgrModel agrRow) {

		DAATransDistributionAgrDetailModel agrDetailRow = new DAATransDistributionAgrDetailModel();
		agrDetailRow.setLimitDetailSysSeq(daaLimitDetailDto.getLimitDetailSysSeq());
		agrDetailRow.setPrntLimitDetailSysSeq((daaLimitDetailDto.getCode().equals(EnumLimitEntity.LT.toString()))
				? daaLimitDetailDto.getLimitDetailSysSeq()
				: daaLimitDetailDto.getParentLimitDetailSysSeq());

		Long limitTypeSysSeq;

		int endindex = daaLimitDetailDto.getCodeValueSysSeq().indexOf(',') == -1
				? daaLimitDetailDto.getCodeValueSysSeq().length()
				: daaLimitDetailDto.getCodeValueSysSeq().indexOf(',');
		limitTypeSysSeq = Long.valueOf(daaLimitDetailDto.getCodeValueSysSeq().substring(0, endindex));

		agrDetailRow.setLimitTypeSysSeq(limitTypeSysSeq);
		agrDetailRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		agrDetailRow.setCodeValueSysSeq(daaLimitDetailDto.getCodeValueSysSeq());
		agrDetailRow.setCode(daaLimitDetailDto.getCode());
		agrDetailRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_FALSE);

		agrRow.addAgrDetailRow(agrDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransDistributionAgrModel daaRow) {

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransDistributionAgrModel agrRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		agrRow.getDaaTransDistributionAgrDetailModel().stream()
				.filter(detail -> detail.getLimitDetailSysSeq().equals(detail.getPrntLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransDistributionAgrExposureModel agrExposureRow = new DAATransDistributionAgrExposureModel();

					agrExposureRow.setAgrLimitDetailSysSeq(ltRow.getLimitDetailSysSeq());
					agrExposureRow.setGrossExposureAmt(exposureAmt);
					agrExposureRow.setGrossExposureAmtCV(exposureAmtCV);
					agrExposureRow.setNetExposureAmt(exposureAmt);
					agrExposureRow.setNetExposureAmtCV(exposureAmtCV);
					agrExposureRow.setCummulativeExposureAmt(exposureAmt);
					agrExposureRow.setCummulativeExposureAmtCV(exposureAmtCV);
					agrExposureRow.setApprovedDistEffectsAmtCV(BigDecimal.ZERO);
					agrExposureRow.setUnapprovedDistEffectsAmtCV(BigDecimal.ZERO);
					agrExposureRow.setBlockedAmtCV(BigDecimal.ZERO);
					agrExposureRow.setMitigatedAmtCV(BigDecimal.ZERO);
					agrExposureRow.setUtilizedAmtCV(BigDecimal.ZERO);
					agrExposureRow.setSubmittedAmtCV(BigDecimal.ZERO);
					agrExposureRow.setIsGross(ltRow.getIsGross());
					agrExposureRow.setLimitTypeSysSeq(ltRow.getLimitTypeSysSeq());
					agrExposureRow.setSubmittedAmt(BigDecimal.ZERO);
					agrExposureRow.setBlockedAmt(BigDecimal.ZERO);
					agrExposureRow.setUtilizedAmt(BigDecimal.ZERO);
					agrExposureRow.setMitigationAmt(BigDecimal.ZERO);
					agrExposureRow.setAppDistEffectAmt(BigDecimal.ZERO);
					agrExposureRow.setUnAppDistEffectAmt(BigDecimal.ZERO);

					agrRow.addAgrExposureRow(agrExposureRow);
				});

	}

	@Override
	public long getActorTypeSysSeq(DAATransDistributionAgrModel agrRow) {

		return agrRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransDistributionAgrModel agrRow) {

		return agrRow.getUwSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransDistributionAgrModel agrRow) {
		return agrRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransDistributionAgrMapper
				.agrLimitDetailDtosToDAALimitDetailDtos(this.agreementLimitService.getAgrLimitDetailForDAA(daaDealInfoDto.getAgrLimitSysSeq(),
						actorSysSeq, daaDealInfoDto.getLegalEntitySysSeq()));

//		if (daaLimitDetailDto.isEmpty()) {
//			throw new CorrCustomException("daa.limitsAreNotDefinedForThisActor", new String[] {
//					String.valueOf(EnumActorType.UW.getActorTypeSysSeq()), String.valueOf(actorSysSeq) });
//		}

		return daaLimitDetailDto;
	}

	public boolean isLimitMasterExists(long cbSysSeq, DAADealInfoDto daaDealInfoDto) {
		//return agreementLimitService.isLimitMasterExists(cbSysSeq);
		return true;
	}

	public void autoCreateLimits(long cbSysSeq, DAADealInfoDto daaDealInfoDto) {

	}

	public EnumLimitCategory getLimitCategory() {
		return EnumLimitCategory.UWLimit;
	}

	public void deleteAllRows(DAADealInfoDto daaDealInfoDto) {
		daaTransDistributionAgrExposureRepository
				.deleteByDaaTransDistributionAgrModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAgrDetailRepository
				.deleteByDaaTransDistributionAgrModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAgrRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}
	
	@Override
	public String getActorCode(Long actorSysSeq) {
		return counterPartyService.getCBName(actorSysSeq);
	}


	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}
	
	public List<DAATransDistributionAgrExposureModel> findAllByDealSysSeq(long distId){
		return daaTransDistributionAgrExposureRepository.findAllByDealSysSeq(distId);
	}	



	public List<DAATransDistributionAgrExposureModel> updateDAAExposureByCcy(List<DAATransDistributionAgrExposureModel> daaAgrExp,BigDecimal avgRate) {
	
		daaAgrExp.forEach(t->{
	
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
		
		return daaAgrExp;

	}

	public List<DAATransDistributionAgrExposureModel> saveExposures(List<DAATransDistributionAgrExposureModel> lstDAADistCustExposure) {
		return 	daaTransDistributionAgrExposureRepository.saveAll(lstDAADistCustExposure);
	}
	
	
	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		
	}


}
