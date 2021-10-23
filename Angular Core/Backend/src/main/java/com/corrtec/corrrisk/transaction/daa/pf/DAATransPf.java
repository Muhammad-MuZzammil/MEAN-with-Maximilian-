package com.corrtec.corrrisk.transaction.daa.pf;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitService;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailService;
import com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail.PortfolioLimitDetailUVService;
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
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransPf extends DAADealActor<DAATransPfModel, DAATransPfDetailModel, DAATransPfExposureModel> {

	private PortfolioLimitDetailService pfLimitDetailService;
	private PortfolioLimitService pfLimitService;
	private DAATransPfMapper daaTransPfMapper;
	private PortfolioLimitDetailUVService pfLimitDetailUVService;
	private BlockTransExposure blockTransExposure;
	private DAATransPfRepository daaTransPfRepository;
	private DAATransPfDetailRepository daaTransPfDetailRepository;
	private DAATransPfExposureRepository daaTransPfExposureRepository;

	@Autowired
	public DAATransPf(PortfolioLimitService pfLimitService, DAATransPfRepository daaTransPfRepository,
			DAATransPfDetailRepository daaTransPfDetailRepository,
			DAATransPfExposureRepository daaTransPfExposureRepository, DAADealActorRepository daaDealActorRepository,
			PortfolioLimitDetailService pfLimitDetailService, DAATransPfMapper daaTransPfMapper,
			SysLimitCategoryService sysLimitCategoryService, PortfolioLimitDetailUVService pfLimitDetailUVService,
			BlockTransExposure blockTransExposure) {

		super(daaTransPfRepository, daaTransPfDetailRepository, daaTransPfExposureRepository, daaDealActorRepository,
				sysLimitCategoryService);

		this.pfLimitDetailService = pfLimitDetailService;
		this.daaTransPfMapper = daaTransPfMapper;
		this.pfLimitService = pfLimitService;
		this.pfLimitDetailUVService = pfLimitDetailUVService;
		this.blockTransExposure = blockTransExposure;
		this.daaTransPfRepository = daaTransPfRepository;
		this.daaTransPfDetailRepository = daaTransPfDetailRepository;
		this.daaTransPfExposureRepository = daaTransPfExposureRepository;

	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCaps(daaDealInfoDto);

	}

	@Override
	public DAATransPfModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAATransPfModel daaTransPfModel = new DAATransPfModel();
		daaTransPfModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransPfModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransPfModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPfModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransPfModel.setPfSysSeq(daaDealInfoDto.getCaps().pop());

		return daaTransPfModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransPfModel PfRow) {

		DAATransPfDetailModel PfDetailRow = new DAATransPfDetailModel();
		PfDetailRow.setPfLimitDetailSysSeq(daaLimitDetailDto.getLimitDetailSysSeq());
		PfDetailRow.setPrntPFLimitDetailSysSeq((daaLimitDetailDto.getCode().equals(EnumLimitEntity.LT.toString()))
				? daaLimitDetailDto.getLimitDetailSysSeq()
				: daaLimitDetailDto.getParentLimitDetailSysSeq());

		Long limitTypeSysSeq;

		int endindex = daaLimitDetailDto.getCodeValueSysSeq().indexOf(',') == -1
				? daaLimitDetailDto.getCodeValueSysSeq().length()
				: daaLimitDetailDto.getCodeValueSysSeq().indexOf(',');
		limitTypeSysSeq = Long.valueOf(daaLimitDetailDto.getCodeValueSysSeq().substring(0, endindex));

		PfDetailRow.setLimitTypeSysSeq(limitTypeSysSeq);
		PfDetailRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		PfDetailRow.setCodeValueSysSeq(daaLimitDetailDto.getCodeValueSysSeq());
		PfDetailRow.setCode(daaLimitDetailDto.getCode());
		PfDetailRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_FALSE);

		PfRow.addPfDetailRow(PfDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransPfModel daaRow) {

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransPfModel PfRow) {
		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		PfRow.getDaaTransPfDetailModel().stream().filter(detail -> detail.getCode().equalsIgnoreCase("LT"))
				.forEach(ltRow -> {

					DAATransPfExposureModel pfExposureRow = new DAATransPfExposureModel();

					pfExposureRow.setPfLimitDetailSysSeq(ltRow.getPfLimitDetailSysSeq());
					pfExposureRow.setGrossExposureAmt(exposureAmt);
					pfExposureRow.setGrossExposureAmtCV(exposureAmtCV);
					pfExposureRow.setNetExposureAmt(exposureAmt);
					pfExposureRow.setNetExposureAmtCV(exposureAmtCV);
					pfExposureRow.setCummulativeExposureAmt(exposureAmt);
					pfExposureRow.setCummulativeExposureAmtCV(exposureAmtCV);
					pfExposureRow.setApprovedDistEffectsAmtCV(BigDecimal.ZERO);
					pfExposureRow.setUnapprovedDistEffectsAmtCV(BigDecimal.ZERO);
					pfExposureRow.setBlockedAmtCV(BigDecimal.ZERO);
					pfExposureRow.setMitigatedAmtCV(BigDecimal.ZERO);
					pfExposureRow.setUtilizedAmtCV(BigDecimal.ZERO);
					pfExposureRow.setSubmittedAmtCV(BigDecimal.ZERO);
					pfExposureRow.setIsGross(ltRow.getIsGross());
					pfExposureRow.setLimitTypeSysSeq(ltRow.getLimitTypeSysSeq());
					pfExposureRow.setSubmittedAmt(BigDecimal.ZERO);
					pfExposureRow.setBlockedAmt(BigDecimal.ZERO);
					pfExposureRow.setUtilizedAmt(BigDecimal.ZERO);
					pfExposureRow.setMitigationAmt(BigDecimal.ZERO);
					pfExposureRow.setAppDistEffectAmt(BigDecimal.ZERO);
					pfExposureRow.setUnAppDistEffectAmt(BigDecimal.ZERO);

					PfRow.addPfExposureRow(pfExposureRow);
					pfExposureRow = blockTransExposure.BlockPfExposure(pfExposureRow, daaDealInfoDto);
				});

	}
	
	
	
	public List<DAATransPfExposureModel> findAllByDealSysSeq(long transId){
		return daaTransPfExposureRepository.findAllByDealSysSeq(transId);
	}

	
	
	public List<DAATransPfExposureModel> updateDAAExposureByCcy(List<DAATransPfExposureModel> daaPfExp,BigDecimal avgRate) {
		
		daaPfExp.forEach(t->{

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
		
		return daaPfExp;

	}
	
	public List<DAATransPfExposureModel> saveExposures(List<DAATransPfExposureModel> lstDAATransPfExposure) {
		return 	daaTransPfExposureRepository.saveAll(lstDAATransPfExposure);
	}
	

	@Override
	public long getActorTypeSysSeq(DAATransPfModel PfRow) {

		return PfRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransPfModel PfRow) {

		return PfRow.getPfSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransPfModel PfRow) {
		return PfRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {
//		Checking
		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransPfMapper
				.pfLimitDetailModelsToDAALimitDetailDtos(this.pfLimitDetailService
						.getPFLimitDetailByPFSysSeqAndLeSysSeq(actorSysSeq, daaDealInfoDto.getLegalEntitySysSeq()));

//		if (daaLimitDetailDto.isEmpty()) {
//			throw new CorrCustomException("daa.limitsAreNotDefinedForThisActor",
//					new String[] { String.valueOf(actorTypeSysSeq), String.valueOf(actorSysSeq) });
//		}

		return daaLimitDetailDto;
	}

	@Override
	public boolean isLimitMasterExists(long pfSysSeq, DAADealInfoDto daaDealInfoDto) {

		return pfLimitService.isLimitMasterExists(pfSysSeq, daaDealInfoDto.getLegalEntitySysSeq());
	}

	@Override
	public void autoCreateLimits(long pfSysSeq, DAADealInfoDto daaDealInfoDto) {

	}

	public EnumLimitCategory getLimitCategory() {
		return EnumLimitCategory.CapLimit;
	}

	public void deleteAllRows(DAADealInfoDto daaDealInfoDto) {
		daaTransPfExposureRepository.deleteByDaaTransPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPfDetailRepository.deleteByDaaTransPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPfRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}
	
	public void deleteAllCustDAAByTransSysSeq(Long pvlTrxSysSeq) {
		daaTransPfExposureRepository.deleteByDaaTransPfModelDealSysSeq(pvlTrxSysSeq);
		daaTransPfDetailRepository.deleteByDaaTransPfModelDealSysSeq(pvlTrxSysSeq);
		daaTransPfRepository.deleteByDealSysSeq(pvlTrxSysSeq);
	}

	

	@Override
	public String getActorCode(Long actorSysSeq) {
		return pfLimitService.getPfName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {

		return null;
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		
	}

}
