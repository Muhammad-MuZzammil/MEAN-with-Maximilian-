package com.corrtec.corrrisk.partbought.daa.ctry;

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
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransPartBoughtCtry extends
		DAADealActor<DAATransPartBoughtCtryModel, DAATransPartBoughtCtryDetailModel, DAATransPartBoughtCtryExposureModel> {

	private CtryLimitDetailService ctryLimitDetailService;
	private CtryLimitService ctryLimitService;
	private DAATransPartBoughtCtryMapper daaTransPartBoughtCtryMapper;
	private CtryLimitDetailUVService ctryLimitDetailUVService;
	private DAATransPartBoughtCtryRepository daaTransPartBoughtCtryRepository;
	private DAATransPartBoughtCtryDetailRepository daaTransPartBoughtCtryDetailRepository;
	private DAATransPartBoughtCtryDetailOptionalRepository daaTransPartBoughtCtryDetailOptionalRepository;
	private DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository;
	private CountryService countryService;

	@Autowired
	public DAATransPartBoughtCtry(CtryLimitService ctryLimitService,
			DAATransPartBoughtCtryRepository daaTransPartBoughtCtryRepository,
			DAATransPartBoughtCtryDetailRepository daaTransPartBoughtCtryDetailRepository,
			DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository,
			DAADealActorRepository daaDealActorRepository, CtryLimitDetailService ctryLimitDetailService,
			DAATransPartBoughtCtryMapper daaTransPartBoughtCtryMapper, SysLimitCategoryService sysLimitCategoryService,
			CtryLimitDetailUVService ctryLimitDetailUVService,
			DAATransPartBoughtCtryDetailOptionalRepository daaTransPartBoughtCtryDetailOptionalRepository, CountryService countryService) {

		super(daaTransPartBoughtCtryRepository, daaTransPartBoughtCtryDetailRepository,
				daaTransPartBoughtCtryExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.ctryLimitDetailService = ctryLimitDetailService;
		this.ctryLimitService = ctryLimitService;
		this.daaTransPartBoughtCtryMapper = daaTransPartBoughtCtryMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.daaTransPartBoughtCtryRepository = daaTransPartBoughtCtryRepository;
		this.daaTransPartBoughtCtryDetailRepository = daaTransPartBoughtCtryDetailRepository;
		this.daaTransPartBoughtCtryExposureRepository = daaTransPartBoughtCtryExposureRepository;
		this.daaTransPartBoughtCtryDetailOptionalRepository = daaTransPartBoughtCtryDetailOptionalRepository;
		this.countryService = countryService;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCountry(daaDealInfoDto.getActors(), daaDealInfoDto);
	}

	@Override
	public DAATransPartBoughtCtryModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransPartBoughtCtryModel daaTransPartBoughtCtryModel = new DAATransPartBoughtCtryModel();
		daaTransPartBoughtCtryModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransPartBoughtCtryModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransPartBoughtCtryModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtCtryModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransPartBoughtCtryModel
				.setCtrySysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));

		return daaTransPartBoughtCtryModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransPartBoughtCtryModel ctryRow) {

		DAATransPartBoughtCtryDetailModel ctryDetailRow = new DAATransPartBoughtCtryDetailModel();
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
			DAATransPartBoughtCtryModel daaRow) {

		DAATransPartBoughtCtryDetailOptionalModel daaDetailOptionalRow = new DAATransPartBoughtCtryDetailOptionalModel();

		daaDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		daaDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		daaDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		daaDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		daaDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		daaRow.addCtryDetailOptionalRow(daaDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransPartBoughtCtryModel ctryRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		ctryRow.getDaaTransPartBoughtCtryDetailModel().stream()
				.filter(detail -> detail.getCtryLimitDetailSysSeq().equals(detail.getParentLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransPartBoughtCtryExposureModel ctryExposureRow = new DAATransPartBoughtCtryExposureModel();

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
	public long getActorTypeSysSeq(DAATransPartBoughtCtryModel ctryRow) {

		return ctryRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransPartBoughtCtryModel ctryRow) {

		return ctryRow.getCtrySysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransPartBoughtCtryModel ctryRow) {
		return ctryRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransPartBoughtCtryMapper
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
		daaTransPartBoughtCtryExposureRepository
				.deleteByDaaTransPartBoughtCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtCtryDetailRepository
				.deleteByDaaTransPartBoughtCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtCtryDetailOptionalRepository
				.deleteByDaaTransPartBoughtCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtCtryRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}
	
	@Override
	public String getActorCode(Long actorSysSeq) {
		return countryService.getCtryName(actorSysSeq);
	}


	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}
	
	public List<DAATransPartBoughtCtryExposureModel> findAllByDealSysSeq(long pbSysSeq){
		return daaTransPartBoughtCtryExposureRepository.findAllByDealSysSeq(pbSysSeq);
	}
	
	
	public List<DAATransPartBoughtCtryExposureModel> updateDAAPBCtryExposureByCcy(List<DAATransPartBoughtCtryExposureModel> daaCtryExp,BigDecimal avgRate) {
		
		
		System.out.println("i m inside updateDAAPBCtryExposureByCcy " + avgRate + " size of table is " + daaCtryExp.size()  );
		daaCtryExp.forEach(t->{
			
					System.out.println("update pb exposure grossexp: "+ t.getGrossExpAmt() + " rate: " + avgRate + " result: "+ t.getGrossExpAmt().divide(avgRate,5, RoundingMode.HALF_UP));
			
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
	
	public List<DAATransPartBoughtCtryExposureModel> savePBCtryExposures(List<DAATransPartBoughtCtryExposureModel> lstDAAPbCtryExposure) {
		return 	daaTransPartBoughtCtryExposureRepository.saveAll(lstDAAPbCtryExposure);
	}
	
	
	
	public void deleteAllCtryDAAByTransSysSeq(Long pvlPbSysSeq) {

		daaTransPartBoughtCtryExposureRepository.deleteByDaaTransPartBoughtCtryModelDealSysSeq(pvlPbSysSeq);
		daaTransPartBoughtCtryDetailRepository.deleteByDaaTransPartBoughtCtryModelDealSysSeq(pvlPbSysSeq);
		daaTransPartBoughtCtryDetailOptionalRepository.deleteByDaaTransPartBoughtCtryModelDealSysSeq(pvlPbSysSeq);
		daaTransPartBoughtCtryRepository.deleteByDealSysSeq(pvlPbSysSeq);
	}
	
	 

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		
	}


}
