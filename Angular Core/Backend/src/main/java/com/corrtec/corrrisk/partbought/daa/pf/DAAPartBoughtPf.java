package com.corrtec.corrrisk.partbought.daa.pf;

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
import com.corrtec.corrrisk.partbought.blockexposure.BlockPartBoughtExposure;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAAPartBoughtPf
		extends DAADealActor<DAAPartBoughtPfModel, DAAPartBoughtPfDetailModel, DAAPartBoughtPfExposureModel> {

	private PortfolioLimitDetailService pfLimitDetailService;
	private PortfolioLimitService pfLimitService;
	private DAAPartBoughtPfMapper daaPartBoughtPfMapper;
	private PortfolioLimitDetailUVService pfLimitDetailUVService;
	private BlockPartBoughtExposure blockPartBoughtExposure;
	private DAAPartBoughtPfRepository daaPartBoughtPfRepository;
	private DAAPartBoughtPfDetailRepository daaPartBoughtPfDetailRepository;
	private DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository;

	@Autowired
	public DAAPartBoughtPf(PortfolioLimitService pfLimitService, DAAPartBoughtPfRepository daaPartBoughtPfRepository,
			DAAPartBoughtPfDetailRepository daaPartBoughtPfDetailRepository,
			DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository,
			DAADealActorRepository daaDealActorRepository, PortfolioLimitDetailService pfLimitDetailService,
			DAAPartBoughtPfMapper daaPartBoughtPfMapper, SysLimitCategoryService sysLimitCategoryService,
			PortfolioLimitDetailUVService pfLimitDetailUVService, BlockPartBoughtExposure blockPartBoughtExposure) {

		super(daaPartBoughtPfRepository, daaPartBoughtPfDetailRepository, daaPartBoughtPfExposureRepository,
				daaDealActorRepository, sysLimitCategoryService);

		this.pfLimitDetailService = pfLimitDetailService;
		this.daaPartBoughtPfMapper = daaPartBoughtPfMapper;
		this.pfLimitService = pfLimitService;
		this.pfLimitDetailUVService = pfLimitDetailUVService;
		this.blockPartBoughtExposure = blockPartBoughtExposure;
		this.daaPartBoughtPfRepository = daaPartBoughtPfRepository;
		this.daaPartBoughtPfDetailRepository = daaPartBoughtPfDetailRepository;
		this.daaPartBoughtPfExposureRepository = daaPartBoughtPfExposureRepository;

	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCaps(daaDealInfoDto);

	}

	@Override
	public DAAPartBoughtPfModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAAPartBoughtPfModel daaPartBoughtPfModel = new DAAPartBoughtPfModel();
		daaPartBoughtPfModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaPartBoughtPfModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaPartBoughtPfModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaPartBoughtPfModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaPartBoughtPfModel.setPfSysSeq(daaDealInfoDto.getCaps().pop());

		return daaPartBoughtPfModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAAPartBoughtPfModel PfRow) {

		DAAPartBoughtPfDetailModel PfDetailRow = new DAAPartBoughtPfDetailModel();
		PfDetailRow.setPfLimitDetailSysSeq(daaLimitDetailDto.getLimitDetailSysSeq());
		PfDetailRow.setPrntPFLimitDetailSysSeq((daaLimitDetailDto.getCode().equals(EnumLimitEntity.LT.toString()))
				? daaLimitDetailDto.getLimitDetailSysSeq()
				: daaLimitDetailDto.getParentLimitDetailSysSeq());

		Long limitTypeSysSeq;

	
//		limitTypeSysSeq = (daaLimitDetailDto.getCode().equals(EnumLimitEntity.LT.toString()))
//				? Long.valueOf(daaLimitDetailDto.getCodeValueSysSeq())
//				: null;

		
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
			DAAPartBoughtPfModel daaRow) {

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAAPartBoughtPfModel PfRow) {
		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		PfRow.getDaaPartBoughtPfDetailModel().stream()
				.filter(detail -> detail.getPfLimitDetailSysSeq().equals(detail.getPrntPFLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAAPartBoughtPfExposureModel pfExposureRow = new DAAPartBoughtPfExposureModel();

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
					pfExposureRow = blockPartBoughtExposure.BlockPfExposure(pfExposureRow, daaDealInfoDto);
				});

	}

	@Override
	public long getActorTypeSysSeq(DAAPartBoughtPfModel PfRow) {

		return PfRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAAPartBoughtPfModel PfRow) {

		return PfRow.getPfSysSeq();
	}

	@Override
	public byte isBlockLimit(DAAPartBoughtPfModel PfRow) {
		return PfRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaPartBoughtPfMapper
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
		daaPartBoughtPfExposureRepository.deleteByDaaPartBoughtPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaPartBoughtPfDetailRepository.deleteByDaaPartBoughtPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaPartBoughtPfRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {

		return null;
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return null;
	}
	
	public List<DAAPartBoughtPfExposureModel> findAllByDealSysSeq(long transId){
		return daaPartBoughtPfExposureRepository.findAllByDealSysSeq(transId);
	}

	
	
	public List<DAAPartBoughtPfExposureModel> updateDAAExposureByCcy(List<DAAPartBoughtPfExposureModel> daaPfExp,BigDecimal avgRate) {
		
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
	
	
	public void deleteAllCustDAAByTransSysSeq(Long pvlPbSysSeq) {

		daaPartBoughtPfExposureRepository.deleteByDaaPartBoughtPfModelDealSysSeq(pvlPbSysSeq);
		daaPartBoughtPfDetailRepository.deleteByDaaPartBoughtPfModelDealSysSeq(pvlPbSysSeq);
		daaPartBoughtPfRepository.deleteByDealSysSeq(pvlPbSysSeq);
	}
	
	
	
	public List<DAAPartBoughtPfExposureModel> saveExposures(List<DAAPartBoughtPfExposureModel> lstDAAPbPfExposure) {
		return 	daaPartBoughtPfExposureRepository.saveAll(lstDAAPbPfExposure);
	}
	
	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		
	}


}
