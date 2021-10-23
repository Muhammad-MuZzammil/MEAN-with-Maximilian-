package com.corrtec.corrrisk.distamend.daa.ctry;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimit.CtryLimitUVModel;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailService;
import com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail.CtryLimitDetailUVService;
import com.corrtec.core.setup.country.CountryService;
import com.corrtec.corrrisk.common.enums.EnumLimitCategory;
import com.corrtec.corrrisk.common.enums.EnumLimitEntity;
import com.corrtec.corrrisk.daa.common.DAAApplicableLimitHierarchyDto;
import com.corrtec.corrrisk.daa.common.DAADealActor;
import com.corrtec.corrrisk.daa.common.DAADealActorRepository;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.daa.common.DAALimitDetailDto;
import com.corrtec.corrrisk.daa.common.DAALimitExposureDto;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistributionAmendCtry extends
		DAADealActor<DAATransDistributionAmendCtryModel, DAATransDistributionAmendCtryDetailModel, DAATransDistributionAmendCtryExposureModel> {

	private CtryLimitDetailService ctryLimitDetailService;
	private CtryLimitService ctryLimitService;
	private DAATransDistributionAmendCtryMapper daaTransDistributionAmendCtryMapper;
	private CtryLimitDetailUVService ctryLimitDetailUVService;
	private DAATransDistributionAmendCtryRepository daaTransDistributionAmendCtryRepository;
	private DAATransDistributionAmendCtryDetailRepository daaTransDistributionAmendCtryDetailRepository;
	private DAATransDistributionAmendCtryDetailOptionalRepository daaTransDistributionAmendCtryDetailOptionalRepository;
	private DAATransDistributionAmendCtryExposureRepository daaTransDistributionAmendCtryExposureRepository;
	private CountryService countryService;

	@Autowired
	public DAATransDistributionAmendCtry(CtryLimitService ctryLimitService,
			DAATransDistributionAmendCtryRepository daaTransDistributionAmendCtryRepository,
			DAATransDistributionAmendCtryDetailRepository daaTransDistributionAmendCtryDetailRepository,
			DAATransDistributionAmendCtryExposureRepository daaTransDistributionAmendCtryExposureRepository,
			DAADealActorRepository daaDealActorRepository, CtryLimitDetailService ctryLimitDetailService,
			DAATransDistributionAmendCtryMapper daaTransDistributionAmendCtryMapper,
			SysLimitCategoryService sysLimitCategoryService, CtryLimitDetailUVService ctryLimitDetailUVService,
			DAATransDistributionAmendCtryDetailOptionalRepository daaTransDistributionAmendCtryDetailOptionalRepository,
			CountryService countryService) {

		super(daaTransDistributionAmendCtryRepository, daaTransDistributionAmendCtryDetailRepository,
				daaTransDistributionAmendCtryExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.ctryLimitDetailService = ctryLimitDetailService;
		this.ctryLimitService = ctryLimitService;
		this.daaTransDistributionAmendCtryMapper = daaTransDistributionAmendCtryMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.daaTransDistributionAmendCtryRepository = daaTransDistributionAmendCtryRepository;
		this.daaTransDistributionAmendCtryDetailRepository = daaTransDistributionAmendCtryDetailRepository;
		this.daaTransDistributionAmendCtryExposureRepository = daaTransDistributionAmendCtryExposureRepository;
		this.daaTransDistributionAmendCtryDetailOptionalRepository = daaTransDistributionAmendCtryDetailOptionalRepository;
		this.countryService = countryService;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCountry(daaDealInfoDto.getActors(), daaDealInfoDto);
	}

	@Override
	public DAATransDistributionAmendCtryModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransDistributionAmendCtryModel daaTransDistributionAmendCtryModel = new DAATransDistributionAmendCtryModel();
		daaTransDistributionAmendCtryModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransDistributionAmendCtryModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransDistributionAmendCtryModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCtryModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransDistributionAmendCtryModel
				.setCtrySysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransDistributionAmendCtryModel.setUwSysSeq(daaDealInfoDto.getUwSysSeq());
		daaTransDistributionAmendCtryModel.setParentDealSysSeq(daaDealInfoDto.getParentSysSeq());

		return daaTransDistributionAmendCtryModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransDistributionAmendCtryModel ctryRow) {

		DAATransDistributionAmendCtryDetailModel ctryDetailRow = new DAATransDistributionAmendCtryDetailModel();
		ctryDetailRow.setCtryLimitDetailSysSeq(daaLimitDetailDto.getLimitDetailSysSeq());
		ctryDetailRow.setParentLimitDetailSysSeq((daaLimitDetailDto.getCode().equals(EnumLimitEntity.LT.toString()))
				? daaLimitDetailDto.getLimitDetailSysSeq()
				: daaLimitDetailDto.getParentLimitDetailSysSeq());

		Long limitTypeSysSeq;

		int endindex = daaLimitDetailDto.getCodeValueSysSeq().indexOf(',') == -1
				? daaLimitDetailDto.getCodeValueSysSeq().length()
				: daaLimitDetailDto.getCodeValueSysSeq().indexOf(',');
		limitTypeSysSeq = Long.valueOf(daaLimitDetailDto.getCodeValueSysSeq().substring(0, endindex));

		ctryDetailRow.setLimitTypeSysSeq(limitTypeSysSeq);
		ctryDetailRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		ctryDetailRow.setCodeValueSysSeq(daaLimitDetailDto.getCodeValueSysSeq());
		ctryDetailRow.setCode(daaLimitDetailDto.getCode());
		ctryDetailRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_FALSE);

		ctryRow.addCtryDetailRow(ctryDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransDistributionAmendCtryModel daaRow) {

		DAATransDistributionAmendCtryDetailOptionalModel daaDetailOptionalRow = new DAATransDistributionAmendCtryDetailOptionalModel();

		daaDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		daaDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		daaDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		daaDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		daaDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		daaRow.addCtryDetailOptionalRow(daaDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransDistributionAmendCtryModel ctryRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		ctryRow.getDaaTransDistributionAmendCtryDetailModel().stream()
				.filter(detail -> detail.getCtryLimitDetailSysSeq().equals(detail.getParentLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransDistributionAmendCtryExposureModel ctryExposureRow = new DAATransDistributionAmendCtryExposureModel();

					ctryExposureRow.setCtryLimitDetailSysSeq(ltRow.getCtryLimitDetailSysSeq());
					ctryExposureRow.setGrossExpAmt(exposureAmt);
					ctryExposureRow.setGrossExpAmtCV(exposureAmtCV);
					ctryExposureRow.setNetExpAmt(exposureAmt);
					ctryExposureRow.setNetExpAmtCV(exposureAmtCV);
					ctryExposureRow.setCumulativeExpAmt(exposureAmt);
					ctryExposureRow.setCumulativeExpAmtCV(exposureAmtCV);
					ctryExposureRow.setAppDistEffectAmtCV(BigDecimal.ZERO);
					ctryExposureRow.setUnAppDistEffectAmtCV(BigDecimal.ZERO);
					ctryExposureRow.setBlockedAmtCv(BigDecimal.ZERO);
					ctryExposureRow.setUtilizedAmtCv(BigDecimal.ZERO);
					ctryExposureRow.setMitigationAmtCv(BigDecimal.ZERO);
					ctryExposureRow.setSubmittedAmtCv(BigDecimal.ZERO);
					ctryExposureRow.setIsGross(ltRow.getIsGross());
					ctryExposureRow.setLimitTypeSysSeq(ltRow.getLimitTypeSysSeq());
					ctryExposureRow.setSubmittedAmt(BigDecimal.ZERO);
					ctryExposureRow.setBlockedAmt(BigDecimal.ZERO);
					ctryExposureRow.setUtilizedAmt(BigDecimal.ZERO);
					ctryExposureRow.setMitigationAmt(BigDecimal.ZERO);
					ctryExposureRow.setAppDistEffectAmt(BigDecimal.ZERO);
					ctryExposureRow.setUnAppDistEffectAmt(BigDecimal.ZERO);

					ctryRow.addCtryExposureRow(ctryExposureRow);
				});

	}

	@Override
	public long getActorTypeSysSeq(DAATransDistributionAmendCtryModel ctryRow) {

		return ctryRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransDistributionAmendCtryModel ctryRow) {

		return ctryRow.getCtrySysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransDistributionAmendCtryModel ctryRow) {
		return ctryRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransDistributionAmendCtryMapper
				.ctryLimitDetailModelsToDAALimitDetailDtos(this.ctryLimitDetailService
						.getCtryLimitDetailByCtrySysSeqAndLeSysSeq(actorSysSeq, daaDealInfoDto.getLegalEntitySysSeq()));

//		if (daaLimitDetailDto.isEmpty()) {
//			throw new CorrCustomException("daa.limitsAreNotDefinedForThisActor",
//					new String[] { String.valueOf(actorTypeSysSeq), String.valueOf(actorSysSeq) });
//		}

		return daaLimitDetailDto;
	}

	public boolean isLimitMasterExists(long ctrySysSeq, DAADealInfoDto daaDealInfoDto) {

		return ctryLimitService.isLimitMasterExists(ctrySysSeq, daaDealInfoDto.getLegalEntitySysSeq());
	}

	public void autoCreateLimits(long ctrySysSeq, DAADealInfoDto daaDealInfoDto) {

		long ctryLimitSysSeq = ctryLimitService.autoCreateLimitMaster(ctrySysSeq, daaDealInfoDto.getLegalEntitySysSeq(),
				daaDealInfoDto.getCuSysSeq());
		ctryLimitDetailUVService.autocreateLimit(ctryLimitSysSeq);
		CtryLimitUVModel ctryLimitUVModel = ctryLimitService.getDetail(ctryLimitSysSeq);
		ctryLimitService.verifyWithRevertChangesConsideration(ctryLimitSysSeq, ctryLimitUVModel.getVersionNo());
	}

	public EnumLimitCategory getLimitCategory() {
		return EnumLimitCategory.CtryLimit;
	}

	public void deleteAllRows(DAADealInfoDto daaDealInfoDto) {
		daaTransDistributionAmendCtryExposureRepository
				.deleteByDaaTransDistributionAmendCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCtryDetailRepository
				.deleteByDaaTransDistributionAmendCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCtryDetailOptionalRepository
				.deleteByDaaTransDistributionAmendCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCtryRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return countryService.getCtryName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}

	public List<DAATransDistributionAmendCtryExposureModel> findAllByDealSysSeq(long transId) {
		return daaTransDistributionAmendCtryExposureRepository.findAllByDealSysSeq(transId);
	}

	public List<DAATransDistributionAmendCtryExposureModel> updateDAAExposureByCcy(
			List<DAATransDistributionAmendCtryExposureModel> daaCtryExp, BigDecimal avgRate) {

		daaCtryExp.forEach(t -> {

			t.setGrossExpAmtCV(t.getGrossExpAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setNetExpAmtCV(t.getNetExpAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setCumulativeExpAmtCV(t.getCumulativeExpAmt().divide(avgRate, 5, RoundingMode.HALF_UP));

			t.setAppDistEffectAmtCV(t.getAppDistEffectAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmt().divide(avgRate, 5, RoundingMode.HALF_UP));

			t.setBlockedAmtCv(t.getBlockedAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setUtilizedAmtCv(t.getUtilizedAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setMitigationAmtCv(t.getMitigationAmt().divide(avgRate, 5, RoundingMode.HALF_UP));
			t.setSubmittedAmtCv(t.getSubmittedAmt().divide(avgRate, 5, RoundingMode.HALF_UP));

		});

		return daaCtryExp;

	}

	public List<DAATransDistributionAmendCtryExposureModel> saveExposures(
			List<DAATransDistributionAmendCtryExposureModel> lstDAADistAmendCtryExposure) {
		return daaTransDistributionAmendCtryExposureRepository.saveAll(lstDAADistAmendCtryExposure);
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {

	}

}
