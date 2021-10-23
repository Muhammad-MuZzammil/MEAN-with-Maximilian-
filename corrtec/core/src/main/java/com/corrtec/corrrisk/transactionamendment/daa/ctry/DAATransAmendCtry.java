package com.corrtec.corrrisk.transactionamendment.daa.ctry;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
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
import com.corrtec.corrrisk.transaction.blockexposure.BlockTransExposure;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureRepository;
import com.corrtec.corrrisk.transactionamendment.blockexposure.BlockTransAmendExposure;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransAmendCtry
		extends DAADealActor<DAATransAmendCtryModel, DAATransAmendCtryDetailModel, DAATransAmendCtryExposureModel> {

	private CtryLimitDetailService ctryLimitDetailService;
	private CtryLimitService ctryLimitService;
	private DAATransAmendCtryMapper daaTransCtryMapper;
	private CtryLimitDetailUVService ctryLimitDetailUVService;
	private BlockTransAmendExposure blockTransAmendExposure;
	private DAATransAmendCtryRepository daaTransAmendCtryRepository;
	private DAATransAmendCtryDetailRepository daaTransAmendCtryDetailRepository;
	private DAATransAmendCtryDetailOptionalRepository daaTransAmendCtryDetailOptionalRepository;
	private DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository;
	private DAATransCtryExposureRepository  daaTransCtryExposureRepository;
	private CountryService countryService;

	@Autowired
	public DAATransAmendCtry(CtryLimitService ctryLimitService, DAATransAmendCtryRepository daaTransAmendCtryRepository,
			DAATransAmendCtryDetailRepository daaTransAmendCtryDetailRepository,
			DAATransAmendCtryExposureRepository daaTransAmendCtryExposureRepository,
			DAADealActorRepository daaDealActorRepository, CtryLimitDetailService ctryLimitDetailService,
			DAATransAmendCtryMapper daaTransAmendCtryMapper, SysLimitCategoryService sysLimitCategoryService,
			CtryLimitDetailUVService ctryLimitDetailUVService, BlockTransAmendExposure blockTransAmendExposure,
			DAATransAmendCtryDetailOptionalRepository daaTransAmendCtryDetailOptionalRepository, CountryService countryService,
			DAATransCtryExposureRepository  daaTransCtryExposureRepository) {

		super(daaTransAmendCtryRepository, daaTransAmendCtryDetailRepository, daaTransAmendCtryExposureRepository,
				daaDealActorRepository, sysLimitCategoryService);

		this.ctryLimitDetailService = ctryLimitDetailService;
		this.ctryLimitService = ctryLimitService;
		this.daaTransCtryMapper = daaTransAmendCtryMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.blockTransAmendExposure = blockTransAmendExposure;
		this.daaTransAmendCtryRepository = daaTransAmendCtryRepository;
		this.daaTransAmendCtryDetailRepository = daaTransAmendCtryDetailRepository;
		this.daaTransAmendCtryExposureRepository = daaTransAmendCtryExposureRepository;
		this.daaTransAmendCtryDetailOptionalRepository = daaTransAmendCtryDetailOptionalRepository;
		this.countryService = countryService;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		if (daaDealInfoDto.getIsGuarantor()) {
			return this.metaInfo.getActorsForGuarantorCountry(daaDealInfoDto.getActors(), daaDealInfoDto);
		} else {
			return this.metaInfo.getActorsForCountry(daaDealInfoDto.getActors(), daaDealInfoDto);
		}
	}

	@Override
	public DAATransAmendCtryModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAATransAmendCtryModel daaTransAmendCtryModel = new DAATransAmendCtryModel();
		daaTransAmendCtryModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransAmendCtryModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransAmendCtryModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransAmendCtryModel.setGuarSysSeq(daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarSysSeq() : null);
		daaTransAmendCtryModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransAmendCtryModel.setCtrySysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransAmendCtryModel.setParentDealSysSeq(daaDealInfoDto.getParentSysSeq());

		return daaTransAmendCtryModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransAmendCtryModel ctryRow) {

		DAATransAmendCtryDetailModel ctryDetailRow = new DAATransAmendCtryDetailModel();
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
		ctryDetailRow.setIsLimitChange(GlobalConstants.BYTE_FALSE);

		ctryRow.addCtryDetailRow(ctryDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransAmendCtryModel ctryRow) {

		DAATransAmendCtryDetailOptionalModel ctryDetailOptionalRow = new DAATransAmendCtryDetailOptionalModel();

		ctryDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		ctryDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		ctryDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		ctryDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		ctryDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		ctryRow.addCtryDetailOptionalRow(ctryDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransAmendCtryModel ctryRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmt()
				: daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmtCV()
				: daaDealInfoDto.getDealBalanceAmtCV();

		ctryRow.getDaaTransAmendCtryDetailModel().stream().filter(detail -> detail.getCode().equalsIgnoreCase("LT"))
				.forEach(ltRow -> {

					DAATransAmendCtryExposureModel ctryExposureRow = new DAATransAmendCtryExposureModel();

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
					ctryExposureRow = blockTransAmendExposure.BlockCtryExposure(ctryExposureRow, daaDealInfoDto);

				});

	}

	@Override
	public long getActorTypeSysSeq(DAATransAmendCtryModel ctryRow) {

		return ctryRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransAmendCtryModel ctryRow) {

		return ctryRow.getCtrySysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransAmendCtryModel ctryRow) {
		return ctryRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransCtryMapper
				.ctryLimitDetailModelsToDAALimitDetailDtos(this.ctryLimitDetailService
						.getCtryLimitDetailByCtrySysSeqAndLeSysSeq(actorSysSeq, daaDealInfoDto.getLegalEntitySysSeq()));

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
		if (daaDealInfoDto.getIsGuarantor()) {
			daaTransAmendCtryExposureRepository
					.deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeq(
							daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransAmendCtryDetailRepository
					.deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeq(
							daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransAmendCtryDetailOptionalRepository
					.deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeq(
							daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());

			daaTransAmendCtryRepository.deleteByDealSysSeqAndGuarSysSeq(daaDealInfoDto.getDealSysSeq(),
					daaDealInfoDto.getGuarSysSeq());

		} else {
			daaTransAmendCtryExposureRepository
					.deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());
			daaTransAmendCtryDetailRepository
					.deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());
			daaTransAmendCtryDetailOptionalRepository
					.deleteByDaaTransAmendCtryModelDealSysSeqAndDaaTransAmendCtryModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());

			daaTransAmendCtryRepository.deleteByDealSysSeqAndGuarSysSeqIsNull(daaDealInfoDto.getDealSysSeq());
		}
	}
	
	public void deleteAllCtryDAAByTransAmendSysSeq(Long pvlTransAmendSysSeq) {
		
		daaTransAmendCtryExposureRepository.deleteByDaaTransAmendCtryModelDealSysSeq(pvlTransAmendSysSeq);
		daaTransAmendCtryDetailRepository.deleteByDaaTransAmendCtryModelDealSysSeq(pvlTransAmendSysSeq);
		daaTransAmendCtryDetailOptionalRepository.deleteByDaaTransAmendCtryModelDealSysSeq(pvlTransAmendSysSeq);
		daaTransAmendCtryRepository.deleteByDealSysSeqAndGuarSysSeqIsNull(pvlTransAmendSysSeq);
		
	}
	
	

	@Override
	public String getActorCode(Long actorSysSeq) {
		return countryService.getCtryName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}

	public List<DAATransAmendCtryExposureModel> findAllCtryExpBySysSeq(long transAmendId) {
		return daaTransAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(transAmendId);
	}

	public List<DAATransAmendCtryExposureModel> findAllByCtryExpPrntDealSysSeq(long PrntDealSysSeq) {
		return daaTransAmendCtryExposureRepository.findAllByCtryExpPrntDealSysSeq(PrntDealSysSeq);
	}

	public List<DAATransAmendCtryExposureModel> updateDAAExposureByCcy(
			List<DAATransAmendCtryExposureModel> daaTransAmendCtryExp, BigDecimal avgRate) {

		daaTransAmendCtryExp.forEach(t -> {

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

		return daaTransAmendCtryExp;

	}

	public List<DAATransAmendCtryExposureModel> saveExposures(
			List<DAATransAmendCtryExposureModel> lstDAATransAmendCtryExposure) {
		return daaTransAmendCtryExposureRepository.saveAll(lstDAATransAmendCtryExposure);
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
			daaTransAmendCtryDetailRepository.updateIsLimitChange(daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getParentSysSeq());
	}

//SHD_A (DistEXP TAG)
 public void updateDistEffectForTACtry(DAADealInfoDto daaDealInfoDto){

	List<DAATransAmendCtryExposureModel> transAmendExpModel =   daaTransAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	 
    List<DAATransCtryExposureModel> transExpModel =  daaTransCtryExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getParentSysSeq());
     
     
    transAmendExpModel.forEach(t->{
    	
    	List<DAATransCtryExposureModel> xpRow = transExpModel.stream()
    		.filter(x-> ( (x.getCtryLimitDetailSysSeq()).equals(t.getCtryLimitDetailSysSeq())))
    		.collect(Collectors.toList());
    	
    	if(xpRow != null && xpRow.size() > 0) {
    		
    		t.setUnAppDistEffectAmt(xpRow.get(0).getUnAppDistEffectAmt());
    		t.setUnAppDistEffectAmtCV(xpRow.get(0).getUnAppDistEffectAmtCV());
    		
    		t.setAppDistEffectAmt(xpRow.get(0).getAppDistEffectAmt());
    		t.setAppDistEffectAmtCV(xpRow.get(0).getAppDistEffectAmtCV());
    	
    	}
    	
    });
    transAmendExpModel=  blockTransAmendExposure.BlockCtryExposure(transAmendExpModel,daaDealInfoDto);
    this.saveExposures(transAmendExpModel);

 }
 
}
