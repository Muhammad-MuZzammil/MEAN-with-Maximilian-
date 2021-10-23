package com.corrtec.corrrisk.partboughtammendment.daa.ctry;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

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
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureModel;
import com.corrtec.corrrisk.partbought.daa.ctry.DAATransPartBoughtCtryExposureRepository;
import com.corrtec.corrrisk.partbought.daa.cust.DAATransPartBoughtCustExposureModel;
import com.corrtec.corrrisk.partboughtammendment.blockexposure.BlockPartBoughtAmendExposure;
import com.corrtec.corrrisk.partboughtammendment.daa.cust.DAATransPartBoughtAmendCustExposureModel;
import com.corrtec.corrrisk.transaction.daa.ctry.DAATransCtryExposureModel;
import com.corrtec.corrrisk.transactionamendment.daa.ctry.DAATransAmendCtryExposureModel;

/**
 * @author Syed Ghulam Dastagir
 */

@Service
public class DAATransPartBoughtAmendCtry extends
		DAADealActor<DAATransPartBoughtAmendCtryModel, DAATransPartBoughtAmendCtryDetailModel, DAATransPartBoughtAmendCtryExposureModel> {

	private CtryLimitDetailService ctryLimitDetailService;
	private CtryLimitService ctryLimitService;
	private DAATransPartBoughtAmendCtryMapper daaTransPartBoughtAmendCtryMapper;
	private CtryLimitDetailUVService ctryLimitDetailUVService;
	private DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository;
	private DAATransPartBoughtAmendCtryDetailRepository daaTransPartBoughtAmendCtryDetailRepository;
	private DAATransPartBoughtAmendCtryDetailOptionalRepository daaTransPartBoughtAmendCtryDetailOptionalRepository;
	private DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository;
	private CountryService countryService;
	private DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository;
	private BlockPartBoughtAmendExposure blockPartBoughtAmendExposure;

	@Autowired
	public DAATransPartBoughtAmendCtry(CtryLimitService ctryLimitService,
			DAATransPartBoughtAmendCtryRepository daaTransPartBoughtAmendCtryRepository,
			DAATransPartBoughtAmendCtryDetailRepository daaTransPartBoughtAmendCtryDetailRepository,
			DAATransPartBoughtAmendCtryExposureRepository daaTransPartBoughtAmendCtryExposureRepository,
			DAADealActorRepository daaDealActorRepository, CtryLimitDetailService ctryLimitDetailService,
			DAATransPartBoughtAmendCtryMapper daaTransPartBoughtAmendCtryMapper, SysLimitCategoryService sysLimitCategoryService,
			CtryLimitDetailUVService ctryLimitDetailUVService,
			DAATransPartBoughtAmendCtryDetailOptionalRepository daaTransPartBoughtAmendCtryDetailOptionalRepository, CountryService countryService,
			DAATransPartBoughtCtryExposureRepository daaTransPartBoughtCtryExposureRepository,BlockPartBoughtAmendExposure blockPartBoughtAmendExposure) {

		super(daaTransPartBoughtAmendCtryRepository, daaTransPartBoughtAmendCtryDetailRepository,
				daaTransPartBoughtAmendCtryExposureRepository, daaDealActorRepository, sysLimitCategoryService);

		this.ctryLimitDetailService = ctryLimitDetailService;
		this.ctryLimitService = ctryLimitService;
		this.daaTransPartBoughtAmendCtryMapper = daaTransPartBoughtAmendCtryMapper;
		this.ctryLimitDetailUVService = ctryLimitDetailUVService;
		this.daaTransPartBoughtAmendCtryRepository = daaTransPartBoughtAmendCtryRepository;
		this.daaTransPartBoughtAmendCtryDetailRepository = daaTransPartBoughtAmendCtryDetailRepository;
		this.daaTransPartBoughtAmendCtryExposureRepository = daaTransPartBoughtAmendCtryExposureRepository;
		this.daaTransPartBoughtAmendCtryDetailOptionalRepository = daaTransPartBoughtAmendCtryDetailOptionalRepository;
		this.countryService = countryService;
		this.daaTransPartBoughtCtryExposureRepository = daaTransPartBoughtCtryExposureRepository;
		this.blockPartBoughtAmendExposure = blockPartBoughtAmendExposure;
	}

	@Override
	public Iterable<SysDealActorModel> getActors(DAADealInfoDto daaDealInfoDto) {
		return this.metaInfo.getActorsForCountry(daaDealInfoDto.getActors(), daaDealInfoDto);
	}

	@Override
	public DAATransPartBoughtAmendCtryModel createDAARow(DAADealInfoDto daaDealInfoDto,
			SysDealActorModel sysDealActorModel) {

		DAATransPartBoughtAmendCtryModel daaTransPartBoughtAmendCtryModel = new DAATransPartBoughtAmendCtryModel();
		daaTransPartBoughtAmendCtryModel.setActorTypeSysSeq(sysDealActorModel.getActorTypeSysSeq());
		daaTransPartBoughtAmendCtryModel.setDealTypeSysSeq(daaDealInfoDto.getDealType());
		daaTransPartBoughtAmendCtryModel.setDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtAmendCtryModel.setIsBlockLimit(sysDealActorModel.getIsBlockLimit());
		daaTransPartBoughtAmendCtryModel
				.setCtrySysSeq(daaDealInfoDto.getActors().get(sysDealActorModel.getActorTypeSysSeq()));
		daaTransPartBoughtAmendCtryModel.setParentSysSeq(daaDealInfoDto.getParentSysSeq());
		return daaTransPartBoughtAmendCtryModel;
	}

	@Override
	public void createDAADetailRow(DAALimitDetailDto daaLimitDetailDto, DAATransPartBoughtAmendCtryModel ctryRow) {

		DAATransPartBoughtAmendCtryDetailModel ctryDetailRow = new DAATransPartBoughtAmendCtryDetailModel();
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
			DAATransPartBoughtAmendCtryModel daaRow) {

		DAATransPartBoughtAmendCtryDetailOptionalModel daaDetailOptionalRow = new DAATransPartBoughtAmendCtryDetailOptionalModel();

		daaDetailOptionalRow.setCodeValueSysSeq(daaApplicableLimitHierarchyDto.getCodeValueSysSeq());
		daaDetailOptionalRow.setCode(daaApplicableLimitHierarchyDto.getCode());
		daaDetailOptionalRow.setIsNonExistingOptionalLimit(GlobalConstants.BYTE_TRUE);

		Long limitTypeSysSeq = daaApplicableLimitHierarchyDto.getLimitTypeSysSeq();

		daaDetailOptionalRow.setLimitTypeSysSeq(daaApplicableLimitHierarchyDto.getLimitTypeSysSeq());
		daaDetailOptionalRow.setIsGross(
				limitTypeSysSeq == null ? null : this.metaInfo.getLimitTypesMap().get(limitTypeSysSeq).getIsGrossLmt());

		daaRow.addCtryDetailOptionalRow(daaDetailOptionalRow);

	}

	public void createDAAExposureRow(DAADealInfoDto daaDealInfoDto, DAATransPartBoughtAmendCtryModel ctryRow) {

		BigDecimal exposureAmt = daaDealInfoDto.getDealBalanceAmt();
		BigDecimal exposureAmtCV = daaDealInfoDto.getDealBalanceAmtCV();

		ctryRow.getDaaTransPartBoughtAmendCtryDetailModel().stream()
				.filter(detail -> detail.getCtryLimitDetailSysSeq().equals(detail.getParentLimitDetailSysSeq()))
				.forEach(ltRow -> {

					DAATransPartBoughtAmendCtryExposureModel ctryExposureRow = new DAATransPartBoughtAmendCtryExposureModel();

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
	public long getActorTypeSysSeq(DAATransPartBoughtAmendCtryModel ctryRow) {

		return ctryRow.getActorTypeSysSeq();
	}

	@Override
	public long getActorSysSeq(DAATransPartBoughtAmendCtryModel ctryRow) {

		return ctryRow.getCtrySysSeq();
	}

	@Override
	public byte isBlockLimit(DAATransPartBoughtAmendCtryModel ctryRow) {
		return ctryRow.getIsBlockLimit();
	}

	@Override
	public List<DAALimitDetailDto> loadLimitDetailsForActorAndLegalEntity(long actorSysSeq, long actorTypeSysSeq,
			DAADealInfoDto daaDealInfoDto) {

		List<DAALimitDetailDto> daaLimitDetailDto = this.daaTransPartBoughtAmendCtryMapper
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
		daaTransPartBoughtAmendCtryExposureRepository
				.deleteByDaaTransPartBoughtAmendCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtAmendCtryDetailRepository
				.deleteByDaaTransPartBoughtAmendCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtAmendCtryDetailOptionalRepository
				.deleteByDaaTransPartBoughtAmendCtryModelDealSysSeq(daaDealInfoDto.getDealSysSeq());
		daaTransPartBoughtAmendCtryRepository.deleteByDealSysSeq(daaDealInfoDto.getDealSysSeq());
	}
	
	@Override
	public String getActorCode(Long actorSysSeq) {
		return countryService.getCtryName(actorSysSeq);
	}


	@Override
	public List<DAALimitExposureDto> fetchDealExposures(long dealSysSeq) {
		return null;
	}
	
	
	public List<DAATransPartBoughtAmendCtryExposureModel> findAllCtryExpBySysSeq(long pbAmendId){
		return daaTransPartBoughtAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(pbAmendId);
	}


	public List<DAATransPartBoughtAmendCtryExposureModel> findAllByCtryExpPrntDealSysSeq(long PrntDealSysSeq){
		return daaTransPartBoughtAmendCtryExposureRepository.findAllByCtryExpPrntDealSysSeq(PrntDealSysSeq);
	}


	public List<DAATransPartBoughtAmendCtryExposureModel> updateDAAExposureByCcy(List<DAATransPartBoughtAmendCtryExposureModel> daaPBAmendCtryExp,BigDecimal avgRate) {
		
		daaPBAmendCtryExp.forEach(t->{

				t.setGrossExpAmtCV(t.getGrossExpAmt().divide(avgRate) );
				t.setNetExpAmtCV(t.getNetExpAmt().divide(avgRate));
				t.setCumulativeExpAmtCV(t.getCumulativeExpAmt().divide(avgRate));
				
				t.setAppDistEffectAmtCV(t.getAppDistEffectAmt().divide(avgRate));
				t.setUnAppDistEffectAmtCV(t.getUnAppDistEffectAmt().divide(avgRate));
				
				t.setBlockedAmtCv(t.getBlockedAmt().divide(avgRate));
				t.setUtilizedAmtCv(t.getUtilizedAmt().divide(avgRate));
				t.setMitigationAmtCv(t.getMitigationAmt().divide(avgRate));
				t.setSubmittedAmtCv(t.getSubmittedAmt().divide(avgRate));

			});
	
	return daaPBAmendCtryExp;

}

	public List<DAATransPartBoughtAmendCtryExposureModel> saveExposures(List<DAATransPartBoughtAmendCtryExposureModel> lstDAAPBAmendCtryExposure) {
		return 	daaTransPartBoughtAmendCtryExposureRepository.saveAll(lstDAAPBAmendCtryExposure);
	}

	@Override
	public void updateIsLimitChange(DAADealInfoDto daaDealInfoDto) {
		daaTransPartBoughtAmendCtryDetailRepository.updateIsLimitChange(daaDealInfoDto.getDealSysSeq(), daaDealInfoDto.getParentSysSeq());		
	}
	

	
	//SHD_A (DistEXP TAG)
	 public void updateDistEffectForPBACtry(DAADealInfoDto daaDealInfoDto){

			List<DAATransPartBoughtAmendCtryExposureModel> pbAmendExpModel =   daaTransPartBoughtAmendCtryExposureRepository.findAllCtryExpByDealSysSeq(daaDealInfoDto.getDealSysSeq());
			 
		    List<DAATransPartBoughtCtryExposureModel> pbExpModel =  daaTransPartBoughtCtryExposureRepository.findAllByDealSysSeq(daaDealInfoDto.getParentSysSeq());
		     
		     
		    pbAmendExpModel.forEach(t->{
		    	System.out.println(t.getCtryLimitDetailSysSeq());
		    	List<DAATransPartBoughtCtryExposureModel> xpRow = pbExpModel.stream()
		    		.filter(x-> ( (x.getCtryLimitDetailSysSeq()) ==(t.getCtryLimitDetailSysSeq())))
		    		.collect(Collectors.toList());
		    	
		    	if(xpRow != null && xpRow.size() > 0) {
		    		System.out.println("inside xprow");
		    		t.setUnAppDistEffectAmt(xpRow.get(0).getUnAppDistEffectAmt());
		    		t.setUnAppDistEffectAmtCV(xpRow.get(0).getUnAppDistEffectAmtCV());
		    		
		    		t.setAppDistEffectAmt(xpRow.get(0).getAppDistEffectAmt());
		    		t.setAppDistEffectAmt(xpRow.get(0).getAppDistEffectAmtCV());
		    	
		    	}
		    	
		    });
		    	
		    pbAmendExpModel=  blockPartBoughtAmendExposure.BlockCtryExposure(pbAmendExpModel,daaDealInfoDto);
		    this.saveExposures(pbAmendExpModel);

		 }

	

}
