package com.corrtec.corrrisk.transaction.daa.ctry;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;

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
import com.corrtec.corrrisk.transaction.blockexposure.BlockTransExposure;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransCtry extends DAADealActor<DAATransCtryModel, DAATransCtryDetailModel, DAATransCtryExposureModel> {

	private CtryLimitDetailService ctryLimitDetailService;
	private CtryLimitService ctryLimitService;
	private DAATransCtryMapper daaTransCtryMapper;
	private CtryLimitDetailUVService ctryLimitDetailUVService;
	private BlockTransExposure blockTransExposure;
	private DAATransCtryRepository daaTransCtryRepository;
	private DAATransCtryDetailRepository daaTransCtryDetailRepository;
	private DAATransCtryDetailOptionalRepository daaTransCtryDetailOptionalRepository;
	private DAATransCtryExposureRepository daaTransCtryExposureRepository;
	private CountryService countryService;

	@Autowired
	public DAATransCtry(CtryLimitService ctryLimitService, DAATransCtryRepository daaTransCtryRepository,
			DAATransCtryDetailRepository daaTransCtryDetailRepository,
			DAATransCtryExposureRepository daaTransCtryExposureRepository,
			DAADealActorRepository daaDealActorRepository, CtryLimitDetailService ctryLimitDetailService,
			DAATransCtryMapper daaTransCtryMapper, SysLimitCategoryService sysLimitCategoryService,
			CtryLimitDetailUVService ctryLimitDetailUVService, BlockTransExposure blockTransExposure,
			DAATransCtryDetailOptionalRepository daaTransCtryDetailOptionalRepository, CountryService countryService) {

		super(daaTransCtryRepository, daaTransCtryDetailRepository, daaTransCtryExposureRepository,
				daaDealActorRepository, sysLimitCategoryService);

		this.ctryLimitDetailService = ctryLimitDetailService;
		this.ctryLimitService = ctryLimitService;
		this.daaTransCtryMapper = daaTransCtryMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.blockTransExposure = blockTransExposure;
		this.daaTransCtryRepository = daaTransCtryRepository;
		this.daaTransCtryDetailRepository = daaTransCtryDetailRepository;
		this.daaTransCtryExposureRepository = daaTransCtryExposureRepository;
		this.daaTransCtryDetailOptionalRepository = daaTransCtryDetailOptionalRepository;
		this.countryService = countryService;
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
	public DAATransCtryModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAATransCtryModel daaTransCtryModel = new DAATransCtryModel();
		daaTransCtryModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransCtryModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransCtryModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransCtryModel.setGuarSysSeq(daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarSysSeq() : null);
		daaTransCtryModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransCtryModel.setCtrySysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));

		return daaTransCtryModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransCtryModel ctryRow) {

		DAATransCtryDetailModel ctryDetailRow = new DAATransCtryDetailModel();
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
			DAATransCtryModel ctryRow) {

		DAATransCtryDetailOptionalModel ctryDetailOptionalRow = new DAATransCtryDetailOptionalModel();

		ctryDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		ctryDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		ctryDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		ctryDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		ctryDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		ctryRow.addCtryDetailOptionalRow(ctryDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransCtryModel ctryRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmt()
				: daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getIsGuarantor() ? daaDealInfoDto.getGuarantorEffectiveAmtCV()
				: daaDealInfoDto.getDealBalanceAmtCV();

		ctryRow.getDaaTransCtryDetailModel().stream().filter(detail -> detail.getCode().equalsIgnoreCase("LT"))
				.forEach(ltRow -> {

					DAATransCtryExposureModel ctryExposureRow = new DAATransCtryExposureModel();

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
					ctryExposureRow = blockTransExposure.BlockCtryExposure(ctryExposureRow, daaDealInfoDto);

				});

	}

	public List<DAATransCtryExposureModel> findAllByDealSysSeq(long transId) {
		return daaTransCtryExposureRepository.findAllByDealSysSeq(transId);
	}

	public List<DAATransCtryExposureModel> updateTransCtryDAAExposureByCcy(List<DAATransCtryExposureModel> daaCtryExp,
			BigDecimal avgRate) {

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

	public List<DAATransCtryExposureModel> saveTransCtryExposures(
			List<DAATransCtryExposureModel> lstDAATransCtryExposure) {
		return daaTransCtryExposureRepository.saveAll(lstDAATransCtryExposure);
	}

	@Override
	public long getActorTypeSysSeq(DAATransCtryModel ctryRow) {

		return ctryRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransCtryModel ctryRow) {

		return ctryRow.getCtrySysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransCtryModel ctryRow) {
		return ctryRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransCtryMapper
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
		if (daaDealInfoDto.getIsGuarantor()) {
			daaTransCtryExposureRepository.deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeq(
					daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransCtryDetailRepository.deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeq(
					daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());
			daaTransCtryDetailOptionalRepository.deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeq(
					daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getGuarSysSeq());

			daaTransCtryRepository.deleteByDealSysSeqAndGuarSysSeq(daaDealInfoDto.getDealSysSeq(),
					daaDealInfoDto.getGuarSysSeq());

		} else {
			daaTransCtryExposureRepository.deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeqIsNull(
					daaDealInfoDto.getDealSysSeq());
			daaTransCtryDetailRepository.deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeqIsNull(
					daaDealInfoDto.getDealSysSeq());
			daaTransCtryDetailOptionalRepository
					.deleteByDaaTransCtryModelDealSysSeqAndDaaTransCtryModelGuarSysSeqIsNull(
							daaDealInfoDto.getDealSysSeq());

			daaTransCtryRepository.deleteByDealSysSeqAndGuarSysSeqIsNull(daaDealInfoDto.getDealSysSeq());
		}
	}
	
	
	
	
	
	
	public void deleteAllCtryDAAByTransSysSeq(Long pvlTransSysSeq) {

		daaTransCtryExposureRepository.deleteByDaaTransCtryModelDealSysSeq(pvlTransSysSeq);
		daaTransCtryDetailRepository.deleteByDaaTransCtryModelDealSysSeq(pvlTransSysSeq);
		daaTransCtryDetailOptionalRepository.deleteByDaaTransCtryModelDealSysSeq(pvlTransSysSeq);
		daaTransCtryRepository.deleteByDealSysSeq(pvlTransSysSeq);
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return countryService.getCtryName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {

	}

}
