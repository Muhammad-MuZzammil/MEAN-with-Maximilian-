package com.corrtec.corrrisk.transactionamendment.daa.pf;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.core.common.GlobalConstants;
import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.core.configuration.businessPolicy.limitCategory.SysLimitCategoryService;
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
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureModel;
import com.corrtec.corrrisk.transaction.daa.pf.DAATransPfExposureRepository;
import com.corrtec.corrrisk.transactionamendment.blockexposure.BlockTransAmendExposure;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransAmendPf
		extends DAADealActor<DAATransAmendPfModel, DAATransAmendPfDetailModel, DAATransAmendPfExposureModel> {

	private PortfolioLimitDetailService pfLimitDetailService;
	private PortfolioLimitService pfLimitService;
	private DAATransAmendPfMapper daaTransAmendPfMapper;
	private PortfolioLimitDetailUVService pfLimitDetailUVService;
	private BlockTransAmendExposure blockTransAmendExposure;
	private DAATransAmendPfRepository daaTransAmendPfRepository;
	private DAATransAmendPfDetailRepository daaTransAmendPfDetailRepository;
	private DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository;
	private DAATransPfExposureRepository daaTransPfExposureRepository;
	

	@Autowired
	public DAATransAmendPf(PortfolioLimitService pfLimitService, DAATransAmendPfRepository daaTransAmendPfRepository,
			DAATransAmendPfDetailRepository daaTransAmendPfDetailRepository,
			DAATransAmendPfExposureRepository daaTransAmendPfExposureRepository, DAADealActorRepository daaDealActorRepository,
			PortfolioLimitDetailService pfLimitDetailService, DAATransAmendPfMapper daaTransAmendPfMapper,
			SysLimitCategoryService sysLimitCategoryService, PortfolioLimitDetailUVService pfLimitDetailUVService,
			BlockTransAmendExposure blockTransAmendExposure,DAATransPfExposureRepository daaTransPfExposureRepository) {

		super(daaTransAmendPfRepository, daaTransAmendPfDetailRepository, daaTransAmendPfExposureRepository,
				daaDealActorRepository, sysLimitCategoryService);

		this.pfLimitDetailService = pfLimitDetailService;
		this.daaTransAmendPfMapper = daaTransAmendPfMapper;
		this.pfLimitService = pfLimitService;
		this.pfLimitDetailUVService = pfLimitDetailUVService;
		this.blockTransAmendExposure = blockTransAmendExposure;
		this.daaTransAmendPfRepository = daaTransAmendPfRepository;
		this.daaTransAmendPfDetailRepository = daaTransAmendPfDetailRepository;
		this.daaTransAmendPfExposureRepository = daaTransAmendPfExposureRepository;
		this.daaTransPfExposureRepository = daaTransPfExposureRepository;

	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCaps(daaDealInfoDto);

	}

	@Override
	public DAATransAmendPfModel createDAARow(DAADealInfoDto daaDealInfoDto, SysDealActorModel sysDealActorModel) {

		DAATransAmendPfModel daaTransAmendPfModel = new DAATransAmendPfModel();
		daaTransAmendPfModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransAmendPfModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransAmendPfModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransAmendPfModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransAmendPfModel.setPfSysSeq(daaDealInfoDto.getCaps().pop());
		daaTransAmendPfModel.setParentDealSysSeq(daaDealInfoDto.getParentSysSeq());

		return daaTransAmendPfModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransAmendPfModel PfRow) {

		DAATransAmendPfDetailModel pfDetailRow = new DAATransAmendPfDetailModel();
		pfDetailRow.setPfLimitDetailSysSeq(daaLimitDetailDto.getLimitDetailSysSeq());
		pfDetailRow.setPrntPFLimitDetailSysSeq((daaLimitDetailDto.getCode().equals(EnumLimitEntity.LT.toString()))
				? daaLimitDetailDto.getLimitDetailSysSeq()
				: daaLimitDetailDto.getParentLimitDetailSysSeq());

		Long limitTypeSysSeq;

		int endindex = daaLimitDetailDto.getCodeValueSysSeq().indexOf(',') == -1
				? daaLimitDetailDto.getCodeValueSysSeq().length()
				: daaLimitDetailDto.getCodeValueSysSeq().indexOf(',');
		limitTypeSysSeq = Long.valueOf(daaLimitDetailDto.getCodeValueSysSeq().substring(0, endindex));

		pfDetailRow.setLimitTypeSysSeq(limitTypeSysSeq);
		pfDetailRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		pfDetailRow.setCodeValueSysSeq(daaLimitDetailDto.getCodeValueSysSeq());
		pfDetailRow.setCode(daaLimitDetailDto.getCode());
		pfDetailRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_FALSE);
		pfDetailRow.setIsLimitChange(GlobalConstants.BYTE_FALSE);
		
		PfRow.addPfDetailRow(pfDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransAmendPfModel daaRow) {

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransAmendPfModel PfRow) {
		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		PfRow.getDaaTransAmendPfDetailModel().stream().filter(detail -> detail.getCode().equalsIgnoreCase("LT"))
				.forEach(ltRow -> {

					DAATransAmendPfExposureModel pfExposureRow = new DAATransAmendPfExposureModel();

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
					pfExposureRow = blockTransAmendExposure.BlockPfExposure(pfExposureRow, daaDealInfoDto);
				});

	}

	@Override
	public long getActorTypeSysSeq(DAATransAmendPfModel PfRow) {

		return PfRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransAmendPfModel PfRow) {

		return PfRow.getPfSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransAmendPfModel PfRow) {
		return PfRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {
//		Checking
		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransAmendPfMapper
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
		daaTransAmendPfExposureRepository.deleteByDaaTransAmendPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransAmendPfDetailRepository.deleteByDaaTransAmendPfModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransAmendPfRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}

	@Override
	public String getActorCode(Long actorSysSeq) {
		return pfLimitService.getPfName(actorSysSeq);
	}

	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {

		return null;
	}
	//SHD_A (DistEXP TAG)
	 public void updateDistEffectForTAPf(DAADealInfoDto daaDealInfoDto){

			List<DAATransAmendPfExposureModel> transAmendExpModel =   daaTransAmendPfExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getDealSysSeq());
			 
		    List<DAATransPfExposureModel> transExpModel =  daaTransPfExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getParentSysSeq());
		     
		     
		    transAmendExpModel.forEach(t->{
		    	
		    	List<DAATransPfExposureModel> xpRow = transExpModel.stream()
		    		.filter(x-> ((x.getPfLimitDetailSysSeq()).equals(t.getPfLimitDetailSysSeq())))
		    		.collect(Collectors.toList());
		    	
		    	if(xpRow != null && xpRow.size() > 0) {
		    		
		    		t.setUnAppDistEffectAmt(xpRow.get(0).getUnAppDistEffectAmt());
		    		t.setUnapprovedDistEffectsAmtCV(xpRow.get(0).getUnapprovedDistEffectsAmtCV());
		    		
		    		t.setAppDistEffectAmt(xpRow.get(0).getAppDistEffectAmt());
		    		t.setApprovedDistEffectsAmtCV(xpRow.get(0).getApprovedDistEffectsAmtCV());
		    	
		    	}
		    	
		    });
		    transAmendExpModel=  blockTransAmendExposure.BlockPfExposure(transAmendExpModel,daaDealInfoDto);
		    daaTransAmendPfExposureRepository.saveAll(transAmendExpModel);

		 }
	
	
	
	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		daaTransAmendPfDetailRepository.updateIsLimitChange(daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getParentSysSeq());	
	}
	

}
