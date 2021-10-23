package com.corrtec.corrrisk.distamend.daa.agr;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitService;
import com.corrtec.core.setup.counterparty.CounterPartyService;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.daa.common.DAAApplicableLimitHierarchyDto;
import com.corrtec.corrrisk.daa.common.DAADealActor;
import com.corrtec.corrrisk.daa.common.DAADealActorRepository;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.distribution.daa.agr.DAATransDistributionAgrExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistributionAmendAgr extends
		DAADealActor<DAATransDistributionAmendAgrModel, DAATransDistributionAmendAgrDetailModel, DAATransDistributionAmendAgrExposureModel> {

	private AgreementLimitService agreementLimitService;
	private DAATransDistributionAmendAgrMapper daaTransDistributionAmendAgrMapper;
	private DAATransDistributionAmendAgrRepository daaTransDistributionAmendAgrRepository;
	private DAATransDistributionAmendAgrDetailRepository daaTransDistributionAmendAgrDetailRepository;
	private DAATransDistributionAmendAgrExposureRepository daaTransDistributionAmendAgrExposureRepository;
	private CounterPartyService counterPartyService;

	@Autowired
	public DAATransDistributionAmendAgr(AgreementLimitService agreementLimitService,
			DAATransDistributionAmendAgrRepository daaTransDistributionAmendAgrRepository,
			DAATransDistributionAmendAgrDetailRepository daaTransDistributionAmendAgrDetailRepository,
			DAATransDistributionAmendAgrExposureRepository daaTransDistributionAmendAgrExposureRepository,
			DAADealActorRepository daaDealActorRepository,
			DAATransDistributionAmendAgrMapper daaTransDistributionAmendAgrMapper,
			SysLimitCategoryService sysLimitCategoryService, CounterPartyService counterPartyService) {

		super(daaTransDistributionAmendAgrRepository, daaTransDistributionAmendAgrDetailRepository,
				daaTransDistributionAmendAgrExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.agreementLimitService = agreementLimitService;
		this.daaTransDistributionAmendAgrMapper = daaTransDistributionAmendAgrMapper;
		this.daaTransDistributionAmendAgrRepository = daaTransDistributionAmendAgrRepository;
		this.daaTransDistributionAmendAgrDetailRepository = daaTransDistributionAmendAgrDetailRepository;
		this.daaTransDistributionAmendAgrExposureRepository = daaTransDistributionAmendAgrExposureRepository;
		this.counterPartyService = counterPartyService;

	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForAgreement(daaDealInfoDto);
	}

	@Override
	public DAATransDistributionAmendAgrModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransDistributionAmendAgrModel daaTransDistributionAmendAgrModel = new DAATransDistributionAmendAgrModel();
		daaTransDistributionAmendAgrModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransDistributionAmendAgrModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransDistributionAmendAgrModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendAgrModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransDistributionAmendAgrModel
				.setUwSysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransDistributionAmendAgrModel.setParentDealSysSeq(daaDealInfoDto.getParentSysSeq());

		return daaTransDistributionAmendAgrModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransDistributionAmendAgrModel agrRow) {

		DAATransDistributionAmendAgrDetailModel agrDetailRow = new DAATransDistributionAmendAgrDetailModel();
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
			DAATransDistributionAmendAgrModel daaRow) {

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransDistributionAmendAgrModel agrRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		agrRow.getDaaTransDistributionAmendAgrDetailModel().stream()
				.filter(detail -> detail.getLimitDetailSysSeq().equals(detail.getPrntLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransDistributionAmendAgrExposureModel agrExposureRow = new DAATransDistributionAmendAgrExposureModel();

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
	public long getActorTypeSysSeq(DAATransDistributionAmendAgrModel agrRow) {

		return agrRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransDistributionAmendAgrModel agrRow) {

		return agrRow.getUwSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransDistributionAmendAgrModel agrRow) {
		return agrRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

//		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransDistributionAmendAgrMapper
//				.agrLimitDetailDtosToDAALimitDetailDtos(this.agreementLimitService.getAgrLimitDetailForDAA(daaDealInfoDto.getAgrLimitSysSeq(),
//						actorSysSeq, daaDealInfoDto.getLegalEntitySysSeq()));

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransDistributionAmendAgrMapper
				.agrLimitDetailDtosToDAALimitDetailDtos(this.agreementLimitService.getAgrLimitDetailForDAA(
						daaDealInfoDto.getAgrLimitSysSeq(), actorSysSeq, daaDealInfoDto.getLegalEntitySysSeq()));

//		if (daaLimitDetailDto.isEmpty()) {
//			throw new CorrCustomException("daa.limitsAreNotDefinedForThisActor", new String[] {
//					String.valueOf(EnumActorType.UW.getActorTypeSysSeq()), String.valueOf(actorSysSeq) });
//		}

		return daaLimitDetailDto;
	}

	public boolean isLimitMasterExists(long cbSysSeq, DAADealInfoDto daaDealInfoDto) {
		// return agreementLimitService.isLimitMasterExists(cbSysSeq);
		return true;
	}

	public void autoCreateLimits(long cbSysSeq, DAADealInfoDto daaDealInfoDto) {

	}

	public EnumLimitCategory getLimitCategory() {
		return EnumLimitCategory.UWLimit;
	}

	public void deleteAllRows(DAADealInfoDto daaDealInfoDto) {
		daaTransDistributionAmendAgrExposureRepository
				.deleteByDaaTransDistributionAmendAgrModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendAgrDetailRepository
				.deleteByDaaTransDistributionAmendAgrModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendAgrRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return counterPartyService.getCBName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}

	public List<DAATransDistributionAmendAgrExposureModel> findAllByDealSysSeq(long distAmendId) {
		return daaTransDistributionAmendAgrExposureRepository.findAllByDealSysSeq(distAmendId);
	}

	public List<DAATransDistributionAmendAgrExposureModel> updateDAAExposureByCcy(
			List<DAATransDistributionAmendAgrExposureModel> daaDAAgrExp, BigDecimal avgRate) {

		daaDAAgrExp.forEach(t -> {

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

		return daaDAAgrExp;

	}

	public List<DAATransDistributionAmendAgrExposureModel> saveExposures(
			List<DAATransDistributionAmendAgrExposureModel> lstDAADistAmendExposure) {
		return daaTransDistributionAmendAgrExposureRepository.saveAll(lstDAADistAmendExposure);
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {

	}

}
