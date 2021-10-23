package com.corrtec.corrrisk.partboughtammendment.daa.pf;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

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
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfDetailRepository;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureModel;
import com.corrtec.corrrisk.partbought.daa.pf.DAAPartBoughtPfExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.blockexposure.BlockPartBoughtAmendExposure;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.pf.DAATransAmendPfExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAAPartBoughtAmendPf
		extends DAADealActor<DAAPartBoughtAmendPfModel, DAAPartBoughtAmendPfDetailModel, DAAPartBoughtAmendPfExposureModel> {

	private PortfolioLimitDetailService pfLimitDetailService;
	private PortfolioLimitService pfLimitService;
	private DAAPartBoughtAmendPfMapper daaPartBoughtAmendPfMapper;
	private PortfolioLimitDetailUVService pfLimitDetailUVService;
	private BlockPartBoughtAmendExposure blockPartBoughtAmendExposure;
	private DAAPartBoughtAmendPfRepository daaPartBoughtAmendPfRepository;
	private DAAPartBoughtAmendPfDetailRepository daaPartBoughtAmendPfDetailRepository;
	private DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository;
	private DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository;

	@Autowired
	public DAAPartBoughtAmendPf(PortfolioLimitService pfLimitService, DAAPartBoughtAmendPfRepository daaPartBoughtAmendPfRepository,
			DAAPartBoughtAmendPfDetailRepository daaPartBoughtAmendPfDetailRepository,
			DAAPartBoughtAmendPfExposureRepository daaPartBoughtAmendPfExposureRepository,
			DAADealActorRepository daaDealActorRepository, PortfolioLimitDetailService pfLimitDetailService,
			DAAPartBoughtAmendPfMapper daaPartBoughtAmendPfMapper, SysLimitCategoryService sysLimitCategoryService,
			PortfolioLimitDetailUVService pfLimitDetailUVService, BlockPartBoughtAmendExposure blockPartBoughtAmendExposure,
			DAAPartBoughtPfExposureRepository daaPartBoughtPfExposureRepository) {

		super(daaPartBoughtAmendPfRepository, daaPartBoughtAmendPfDetailRepository, daaPartBoughtAmendPfExposureRepository,
				daaDealActorRepository, sysLimitCategoryService);

		this.pfLimitDetailService = pfLimitDetailService;
		this.daaPartBoughtAmendPfMapper = daaPartBoughtAmendPfMapper;
		this.pfLimitService = pfLimitService;
		this.pfLimitDetailUVService = pfLimitDetailUVService;
		this.blockPartBoughtAmendExposure = blockPartBoughtAmendExposure;
		this.daaPartBoughtAmendPfRepository = daaPartBoughtAmendPfRepository;
		this.daaPartBoughtAmendPfDetailRepository = daaPartBoughtAmendPfDetailRepository;
		this.daaPartBoughtAmendPfExposureRepository = daaPartBoughtAmendPfExposureRepository;
		this.daaPartBoughtPfExposureRepository = daaPartBoughtPfExposureRepository;

	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCaps(daaDealInfoDto);

	}

	@Override
	public DAAPartBoughtAmendPfModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAAPartBoughtAmendPfModel daaPartBoughtAmendPfModel = new DAAPartBoughtAmendPfModel();
		daaPartBoughtAmendPfModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaPartBoughtAmendPfModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaPartBoughtAmendPfModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaPartBoughtAmendPfModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaPartBoughtAmendPfModel.setPfSysSeq(daaDealInfoDto.getCaps().pop());
		daaPartBoughtAmendPfModel.setParentSysSeq(daaDealInfoDto.getParentSysSeq());
		return daaPartBoughtAmendPfModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAAPartBoughtAmendPfModel PfRow) {

		DAAPartBoughtAmendPfDetailModel PfDetailRow = new DAAPartBoughtAmendPfDetailModel();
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
		PfDetailRow.setIsLimitChange(GlobalConstants.BYTE_FALSE);
		
		PfRow.addPfDetailRow(PfDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAAPartBoughtAmendPfModel daaRow) {

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAAPartBoughtAmendPfModel PfRow) {
		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		PfRow.getDaaPartBoughtAmendPfDetailModel().stream()
				.filter(detail -> detail.getPfLimitDetailSysSeq().equals(detail.getPrntPFLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAAPartBoughtAmendPfExposureModel pfExposureRow = new DAAPartBoughtAmendPfExposureModel();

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
					//pfExposureRow = blockPartBoughtExposure.BlockPfExposure(pfExposureRow, daaDealInfoDto);
				});

	}

	@Override
	public long getActorTypeSysSeq(DAAPartBoughtAmendPfModel PfRow) {

		return PfRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAAPartBoughtAmendPfModel PfRow) {

		return PfRow.getPfSysSeq();
	}

	@Override
	public byte isBlockLimit(DAAPartBoughtAmendPfModel PfRow) {
		return PfRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaPartBoughtAmendPfMapper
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
		daaPartBoughtAmendPfExposureRepository.deleteByDaaPartBoughtAmendPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaPartBoughtAmendPfDetailRepository.deleteByDaaPartBoughtAmendPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaPartBoughtAmendPfRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {

		return null;
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return null;
	}
	
	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		daaPartBoughtAmendPfDetailRepository.updateIsLimitChange(daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getParentSysSeq());
	}
	
	//SHD_A (DistEXP TAG)
	 public void updateDistEffectForPBAPf(DAADealInfoDto daaDealInfoDto){

			List<DAAPartBoughtAmendPfExposureModel> pbAmendExpModel =   daaPartBoughtAmendPfExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getDealSysSeq());
			 
		    List<DAAPartBoughtPfExposureModel> pbExpModel =  daaPartBoughtPfExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getParentSysSeq());
		     
		     
		    pbAmendExpModel.forEach(t->{
		    	
		    	List<DAAPartBoughtPfExposureModel> xpRow = pbExpModel.stream()
		    		.filter(x-> ((x.getPfLimitDetailSysSeq()).equals(t.getPfLimitDetailSysSeq())))
		    		.collect(Collectors.toList());
		    	
		    	if(xpRow != null && xpRow.size() > 0) {
		    		
		    		t.setUnAppDistEffectAmt(xpRow.get(0).getUnAppDistEffectAmt());
		    		t.setUnapprovedDistEffectsAmtCV(xpRow.get(0).getUnapprovedDistEffectsAmtCV());
		    		
		    		t.setAppDistEffectAmt(xpRow.get(0).getAppDistEffectAmt());
		    		t.setApprovedDistEffectsAmtCV(xpRow.get(0).getApprovedDistEffectsAmtCV());
		    	
		    	}
		    	
		    });
		    pbAmendExpModel=  blockPartBoughtAmendExposure.BlockPfExposure(pbAmendExpModel,daaDealInfoDto);
		    daaPartBoughtAmendPfExposureRepository.saveAll(pbAmendExpModel);

		 }


}
