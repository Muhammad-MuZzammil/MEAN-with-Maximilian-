package com.corrtec.corrrisk.distribution.daa.ctry;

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
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistributionCtry extends
		DAADealActor<DAATransDistributionCtryModel, DAATransDistributionCtryDetailModel, DAATransDistributionCtryExposureModel> {

	private CtryLimitDetailService ctryLimitDetailService;
	private CtryLimitService ctryLimitService;
	private DAATransDistributionCtryMapper daaTransDistributionCtryMapper;
	private CtryLimitDetailUVService ctryLimitDetailUVService;
	private DAATransDistributionCtryRepository daaTransDistributionCtryRepository;
	private DAATransDistributionCtryDetailRepository daaTransDistributionCtryDetailRepository;
	private DAATransDistributionCtryDetailOptionalRepository daaTransDistributionCtryDetailOptionalRepository;
	private DAATransDistributionCtryExposureRepository daaTransDistributionCtryExposureRepository;
	private CountryService countryService;

	@Autowired
	public DAATransDistributionCtry(CtryLimitService ctryLimitService,
			DAATransDistributionCtryRepository daaTransDistributionCtryRepository,
			DAATransDistributionCtryDetailRepository daaTransDistributionCtryDetailRepository,
			DAATransDistributionCtryExposureRepository daaTransDistributionCtryExposureRepository,
			DAADealActorRepository daaDealActorRepository, CtryLimitDetailService ctryLimitDetailService,
			DAATransDistributionCtryMapper daaTransDistributionCtryMapper,
			SysLimitCategoryService sysLimitCategoryService, CtryLimitDetailUVService ctryLimitDetailUVService,
			DAATransDistributionCtryDetailOptionalRepository daaTransDistributionCtryDetailOptionalRepository, CountryService countryService) {

		super(daaTransDistributionCtryRepository, daaTransDistributionCtryDetailRepository,
				daaTransDistributionCtryExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.ctryLimitDetailService = ctryLimitDetailService;
		this.ctryLimitService = ctryLimitService;
		this.daaTransDistributionCtryMapper = daaTransDistributionCtryMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.daaTransDistributionCtryRepository = daaTransDistributionCtryRepository;
		this.daaTransDistributionCtryDetailRepository = daaTransDistributionCtryDetailRepository;
		this.daaTransDistributionCtryExposureRepository = daaTransDistributionCtryExposureRepository;
		this.daaTransDistributionCtryDetailOptionalRepository = daaTransDistributionCtryDetailOptionalRepository;
		this.countryService=countryService;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCountry(daaDealInfoDto.getActors(), daaDealInfoDto);
	}

	@Override
	public DAATransDistributionCtryModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransDistributionCtryModel daaTransDistributionCtryModel = new DAATransDistributionCtryModel();
		daaTransDistributionCtryModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransDistributionCtryModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransDistributionCtryModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCtryModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransDistributionCtryModel
				.setCtrySysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransDistributionCtryModel.setUwSysSeq(daaDealInfoDto.getUwSysSeq());

		return daaTransDistributionCtryModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransDistributionCtryModel ctryRow) {

		DAATransDistributionCtryDetailModel ctryDetailRow = new DAATransDistributionCtryDetailModel();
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
			DAATransDistributionCtryModel daaRow) {

		DAATransDistributionCtryDetailOptionalModel daaDetailOptionalRow = new DAATransDistributionCtryDetailOptionalModel();

		daaDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		daaDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		daaDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		daaDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		daaDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		daaRow.addCtryDetailOptionalRow(daaDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransDistributionCtryModel ctryRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		ctryRow.getDaaTransDistributionCtryDetailModel().stream()
				.filter(detail -> detail.getCtryLimitDetailSysSeq().equals(detail.getParentLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransDistributionCtryExposureModel ctryExposureRow = new DAATransDistributionCtryExposureModel();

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
	public long getActorTypeSysSeq(DAATransDistributionCtryModel ctryRow) {

		return ctryRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransDistributionCtryModel ctryRow) {

		return ctryRow.getCtrySysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransDistributionCtryModel ctryRow) {
		return ctryRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransDistributionCtryMapper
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
		daaTransDistributionCtryExposureRepository
				.deleteByDaaTransDistributionCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCtryDetailRepository
				.deleteByDaaTransDistributionCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCtryDetailOptionalRepository
				.deleteByDaaTransDistributionCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionCtryRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return countryService.getCtryName(actorSysSeq);
	}

	
	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}
	
	public List<DAATransDistributionCtryExposureModel> findAllByDealSysSeq(long distId){
		return daaTransDistributionCtryExposureRepository.findAllByDealSysSeq(distId);
	}	



	public List<DAATransDistributionCtryExposureModel> updateDAAExposureByCcy(List<DAATransDistributionCtryExposureModel> daaCtryExp,BigDecimal avgRate) {
	
		daaCtryExp.forEach(t->{
	
					t.setGrossExpAmtCV(t.getGrossExpAmt().divide(avgRate,5, RoundingMode.HALF_UP) );
					t.setNetExpAmtCV(t.getNetExpAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setCumulativeExpAmtCV(t.getCumulativeExpAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					
					t.setAppDistEffectAmtCV(t.getAppDistEffectAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					
					t.setBlockedAmtCv(t.getBlockedAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setUtilizedAmtCv(t.getUtilizedAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setMitigationAmtCv(t.getMitigationAmt().divide(avgRate,5, RoundingMode.HALF_UP));
					t.setSubmittedAmtCv(t.getSubmittedAmt().divide(avgRate,5, RoundingMode.HALF_UP));
	
				});
		
		return daaCtryExp;

	}

	public List<DAATransDistributionCtryExposureModel> saveExposures(List<DAATransDistributionCtryExposureModel> lstDAADistCtryExposure) {
		return 	daaTransDistributionCtryExposureRepository.saveAll(lstDAADistCtryExposure);
	}
	
	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		
	}


}
