package com.corrtec.corrrisk.partboughtammendment.daa.cust;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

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
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureRepository;
import com.corrtec.corrrisk.partboughtammendment.blockexposure.BlockPartBoughtAmendExposure;
import com.corrtec.corrrisk.transaction.daa.cust.DAATransCustExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.cust.DAATransAmendCustExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransPartBoughtAmendCust extends
		DAADealActor<DAATransPartBoughtAmendCustModel, DAATransPartBoughtAmendCustDetailModel, DAATransPartBoughtAmendCustExposureModel> {

	private CBLimitDetailService cbLimitDetailService;
	private CBLimitService cbLimitService;
	private DAATransPartBoughtAmendCustMapper daaTransPartBoughtAmendCustMapper;
	private CBLimitDetailUVService cbLimitDetailUVService;
	private DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository;
	private DAATransPartBoughtAmendCustDetailRepository daaTransPartBoughtAmendCustDetailRepository;
	private DAATransPartBoughtAmendCustDetailOptionalRepository daaTransPartBoughtAmendCustDetailOptionalRepository;
	private DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository;
	private DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository;
	private BlockPartBoughtAmendExposure blockPartBoughtAmendExposure;
	private CounterPartyService counterPartyService;

	@Autowired
	public DAATransPartBoughtAmendCust(CBLimitService cbLimitService,
			DAATransPartBoughtAmendCustRepository daaTransPartBoughtAmendCustRepository,
			DAATransPartBoughtAmendCustDetailRepository daaTransPartBoughtAmendCustDetailRepository,
			DAATransPartBoughtAmendCustExposureRepository daaTransPartBoughtAmendCustExposureRepository,
			DAADealActorRepository daaDealActorRepository, CBLimitDetailService cbLimitDetailService,
			DAATransPartBoughtAmendCustMapper daaTransPartBoughtAmendCustMapper, SysLimitCategoryService sysLimitCategoryService,
			CBLimitDetailUVService cbLimitDetailUVService,
			DAATransPartBoughtAmendCustDetailOptionalRepository daaTransPartBoughtAmendCustDetailOptionalRepository, 	CounterPartyService counterPartyService,
			DAATransPartBoughtCustExposureRepository daaTransPartBoughtCustExposureRepository,BlockPartBoughtAmendExposure blockPartBoughtAmendExposure) {

		super(daaTransPartBoughtAmendCustRepository, daaTransPartBoughtAmendCustDetailRepository,
				daaTransPartBoughtAmendCustExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.cbLimitDetailService = cbLimitDetailService;
		this.daaTransPartBoughtAmendCustMapper = daaTransPartBoughtAmendCustMapper;
		this.cbLimitService = cbLimitService;
		this.cbLimitDetailUVService = cbLimitDetailUVService;
		this.daaTransPartBoughtAmendCustRepository = daaTransPartBoughtAmendCustRepository;
		this.daaTransPartBoughtAmendCustDetailRepository = daaTransPartBoughtAmendCustDetailRepository;
		this.daaTransPartBoughtAmendCustExposureRepository = daaTransPartBoughtAmendCustExposureRepository;
		this.daaTransPartBoughtAmendCustDetailOptionalRepository = daaTransPartBoughtAmendCustDetailOptionalRepository;
		this.counterPartyService = counterPartyService;
		this.daaTransPartBoughtCustExposureRepository = daaTransPartBoughtCustExposureRepository;
		this.blockPartBoughtAmendExposure = blockPartBoughtAmendExposure;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCustomer(daaDealInfoDto.getActors(), daaDealInfoDto);
	}

	@Override
	public DAATransPartBoughtAmendCustModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransPartBoughtAmendCustModel daaTransPartBoughtAmendCustModel = new DAATransPartBoughtAmendCustModel();
		daaTransPartBoughtAmendCustModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransPartBoughtAmendCustModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransPartBoughtAmendCustModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtAmendCustModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransPartBoughtAmendCustModel.setCbSysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransPartBoughtAmendCustModel.setParentSysSeq(daaDealInfoDto.getParentSysSeq());
		return daaTransPartBoughtAmendCustModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransPartBoughtAmendCustModel custRow) {

		DAATransPartBoughtAmendCustDetailModel custDetailRow = new DAATransPartBoughtAmendCustDetailModel();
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
		custDetailRow.setIsLimitChange(GlobalConstants.BYTE_FALSE);
		
		custRow.addCustDetailRow(custDetailRow);

	}

	@Override
	public void createDAADetailRow(DAAApplicableLimitHierarchyDto daaApplicableLimitHierarchyDto,
			DAATransPartBoughtAmendCustModel daaRow) {

		DAATransPartBoughtAmendCustDetailOptionalModel daaDetailOptionalRow = new DAATransPartBoughtAmendCustDetailOptionalModel();

		daaDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		daaDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		daaDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		daaDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		daaDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		daaRow.addCustDetailOptionalRow(daaDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransPartBoughtAmendCustModel custRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		custRow.getDaaTransPartBoughtAmendCustDetailModel().stream()
				.filter(detail -> detail.getCbLimitDetailSysSeq().equals(detail.getPrntCBLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransPartBoughtAmendCustExposureModel custExposureRow = new DAATransPartBoughtAmendCustExposureModel();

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
	public long getActorTypeSysSeq(DAATransPartBoughtAmendCustModel custRow) {

		return custRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransPartBoughtAmendCustModel custRow) {

		return custRow.getCbSysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransPartBoughtAmendCustModel custRow) {
		return custRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransPartBoughtAmendCustMapper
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
		daaTransPartBoughtAmendCustExposureRepository
				.deleteByDaaTransPartBoughtAmendCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtAmendCustDetailRepository
				.deleteByDaaTransPartBoughtAmendCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtAmendCustDetailOptionalRepository
				.deleteByDaaTransPartBoughtAmendCustModelDealSysSeq(daaDealInfoDto.getDealSysSeq());

		daaTransPartBoughtAmendCustRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}
	
	@Override
	public String getActorCode(Long actorSysSeq) {
		return counterPartyService.getCBName(actorSysSeq);
	}


	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}
	
	public List<DAATransPartBoughtAmendCustExposureModel> findAllCustExpByDealSysSeq(long pbAmendId){
		return daaTransPartBoughtAmendCustExposureRepository.findAllCustExpByDealSysSeq(pbAmendId);
	}
	
	public List<DAATransPartBoughtAmendCustExposureModel> findAllCustExpByPrntDealSysSeq(long prntDealSysSeq){
		return daaTransPartBoughtAmendCustExposureRepository.findAllCustExpByDealSysSeqPrntDealSysSeq(prntDealSysSeq);
	}
	
	public List<DAATransPartBoughtAmendCustExposureModel> updateDAAExposureByCcy(List<DAATransPartBoughtAmendCustExposureModel> daaCustExp,BigDecimal avgRate) {
		
		daaCustExp.forEach(t->{

					t.setGrossExposureAmtCV(t.getGrossExposureAmt().divide(avgRate) );
					t.setNetExposureAmtCV(t.getNetExposureAmt().divide(avgRate));
					t.setCummulativeExposureAmtCV(t.getCummulativeExposureAmt().divide(avgRate));
					
					t.setApprovedDistEffectsAmtCV(t.getAppDistEffectAmt().divide(avgRate));
					t.setUnapprovedDistEffectsAmtCV(t.getUnAppDistEffectAmt().divide(avgRate));
					
					t.setBlockedAmtCV(t.getBlockedAmt().divide(avgRate));
					t.setUtilizedAmtCV(t.getUtilizedAmt().divide(avgRate));
					t.setMitigatedAmtCV(t.getMitigationAmt().divide(avgRate));
					t.setSubmittedAmtCV(t.getSubmittedAmt().divide(avgRate));

				});
		
		return daaCustExp;

	}
	
	public List<DAATransPartBoughtAmendCustExposureModel> saveExposures(List<DAATransPartBoughtAmendCustExposureModel> lstDAAPBAmendCustExposure) {
		return 	daaTransPartBoughtAmendCustExposureRepository.saveAll(lstDAAPBAmendCustExposure);
	}
	

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		daaTransPartBoughtAmendCustDetailRepository.updateIsLimitChange(daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getParentSysSeq());
	}
	
	//SHD_A (DistEXP TAG)
	 public void updateDistEffectForPBACust(DAADealInfoDto daaDealInfoDto){

			List<DAATransPartBoughtAmendCustExposureModel> pbAmendExpModel =   daaTransPartBoughtAmendCustExposureRepository.findAllCustExpByDealSysSeq(daaDealInfoDto.getDealSysSeq());
			 
		    List<DAATransPartBoughtCustExposureModel> pbExpModel =  daaTransPartBoughtCustExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getParentSysSeq());
		     
		     
		    pbAmendExpModel.forEach(t->{
		    	System.out.println(t.getCbLimitDetailSysSeq());
		    	List<DAATransPartBoughtCustExposureModel> xpRow = pbExpModel.stream()
		    		.filter(x-> ( (x.getCbLimitDetailSysSeq()) ==(t.getCbLimitDetailSysSeq())))
		    		.collect(Collectors.toList());
		    	
		    	if(xpRow != null && xpRow.size() > 0) {
		    		System.out.println("inside xprow");
		    		t.setUnAppDistEffectAmt(xpRow.get(0).getUnAppDistEffectAmt());
		    		t.setUnapprovedDistEffectsAmtCV(xpRow.get(0).getUnapprovedDistEffectsAmtCV());
		    		
		    		t.setAppDistEffectAmt(xpRow.get(0).getAppDistEffectAmt());
		    		t.setApprovedDistEffectsAmtCV(xpRow.get(0).getApprovedDistEffectsAmtCV());
		    	
		    	}
		    	
		    });
		    	
		    pbAmendExpModel=  blockPartBoughtAmendExposure.BlockCustExposure(pbAmendExpModel,daaDealInfoDto);
		    this.saveExposures(pbAmendExpModel);

		 }

	

}
