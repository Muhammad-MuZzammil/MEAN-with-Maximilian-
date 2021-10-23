package com.corrtec.corrrisk.distamend.daa.cust;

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
import com.corrtec.corrrisk.distamend.daa.ctry.DAATransDistributionAmendCtryExposureModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryDetailModel;
import com.corrtec.corrrisk.distribution.daa.ctry.DAATransDistributionCtryModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransDistributionAmendCust extends
		DAADealActor<DAATransDistributionAmendCustModel, DAATransDistributionAmendCustDetailModel, DAATransDistributionAmendCustExposureModel> {

	private CBLimitDetailService cbLimitDetailService;
	private CBLimitService cbLimitService;
	private DAATransDistributionAmendCustMapper daaTransDistributionAmendCustMapper;
	private CBLimitDetailUVService cbLimitDetailUVService;
	private DAATransDistributionAmendCustRepository daaTransDistributionAmendCustRepository;
	private DAATransDistributionAmendCustDetailRepository daaTransDistributionAmendCustDetailRepository;
	private DAATransDistributionAmendCustDetailOptionalRepository daaTransDistributionAmendCustDetailOptionalRepository;
	private DAATransDistributionAmendCustExposureRepository daaTransDistributionAmendCustExposureRepository;
	private CounterPartyService counterPartyService;

	@Autowired
	public DAATransDistributionAmendCust(CBLimitService cbLimitService,
			DAATransDistributionAmendCustRepository daaTransDistributionAmendCustRepository,
			DAATransDistributionAmendCustDetailRepository daaTransDistributionAmendCustDetailRepository,
			DAATransDistributionAmendCustExposureRepository daaTransDistributionAmendCustExposureRepository,
			DAADealActorRepository daaDealActorRepository, CBLimitDetailService cbLimitDetailService,
			DAATransDistributionAmendCustMapper daaTransDistributionAmendCustMapper,
			SysLimitCategoryService sysLimitCategoryService, CBLimitDetailUVService cbLimitDetailUVService,
			DAATransDistributionAmendCustDetailOptionalRepository daaTransDistributionAmendCustDetailOptionalRepository,
			CounterPartyService counterPartyService) {

		super(daaTransDistributionAmendCustRepository, daaTransDistributionAmendCustDetailRepository,
				daaTransDistributionAmendCustExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransDistributionAmendCustMapper = daaTransDistributionAmendCustMapper;
		this.cbLimitService = cbLimitService;
		this.cbLimitDetailUVService = cbLimitDetailUVService;
		this.daaTransDistributionAmendCustRepository = daaTransDistributionAmendCustRepository;
		this.daaTransDistributionAmendCustDetailRepository = daaTransDistributionAmendCustDetailRepository;
		this.daaTransDistributionAmendCustExposureRepository = daaTransDistributionAmendCustExposureRepository;
		this.daaTransDistributionAmendCustDetailOptionalRepository = daaTransDistributionAmendCustDetailOptionalRepository;
		this.counterPartyService = counterPartyService;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCustomer(daaDealInfoDto.getActors(), daaDealInfoDto);
	}

	@Override
	public DAATransDistributionAmendCustModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransDistributionAmendCustModel daaTransDistributionAmendCustModel = new DAATransDistributionAmendCustModel();
		daaTransDistributionAmendCustModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransDistributionAmendCustModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransDistributionAmendCustModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCustModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransDistributionAmendCustModel
				.setCbSysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransDistributionAmendCustModel.setUwSysSeq(daaDealInfoDto.getUwSysSeq());
		daaTransDistributionAmendCustModel.setParentDealSysSeq(daaDealInfoDto.getParentSysSeq());

		return daaTransDistributionAmendCustModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransDistributionAmendCustModel custRow) {

		DAATransDistributionAmendCustDetailModel custDetailRow = new DAATransDistributionAmendCustDetailModel();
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
			DAATransDistributionAmendCustModel daaRow) {

		DAATransDistributionAmendCustDetailOptionalModel daaDetailOptionalRow = new DAATransDistributionAmendCustDetailOptionalModel();

		daaDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		daaDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		daaDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		daaDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		daaDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		daaRow.addCustDetailOptionalRow(daaDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransDistributionAmendCustModel custRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		custRow.getDaaTransDistributionAmendCustDetailModel().stream()
				.filter(detail -> detail.getCbLimitDetailSysSeq().equals(detail.getPrntCBLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransDistributionAmendCustExposureModel custExposureRow = new DAATransDistributionAmendCustExposureModel();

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
	public long getActorTypeSysSeq(DAATransDistributionAmendCustModel custRow) {

		return custRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransDistributionAmendCustModel custRow) {

		return custRow.getCbSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransDistributionAmendCustModel custRow) {
		return custRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransDistributionAmendCustMapper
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
		daaTransDistributionAmendCustExposureRepository
				.deleteByDaaTransDistributionAmendCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCustDetailRepository
				.deleteByDaaTransDistributionAmendCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCustDetailOptionalRepository
				.deleteByDaaTransDistributionAmendCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransDistributionAmendCustRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return counterPartyService.getCBName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}

	public List<DAATransDistributionAmendCustExposureModel> findAllByDealSysSeq(long distAmendId) {
		return daaTransDistributionAmendCustExposureRepository.findAllByDealSysSeq(distAmendId);
	}

	public List<DAATransDistributionAmendCustExposureModel> updateDAAExposureByCcy(
			List<DAATransDistributionAmendCustExposureModel> daaCustExp, BigDecimal avgRate) {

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

	public List<DAATransDistributionAmendCustExposureModel> saveExposures(
			List<DAATransDistributionAmendCustExposureModel> lstDAADistAmendCustExposure) {
		return daaTransDistributionAmendCustExposureRepository.saveAll(lstDAADistAmendCustExposure);
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {

	}

}
