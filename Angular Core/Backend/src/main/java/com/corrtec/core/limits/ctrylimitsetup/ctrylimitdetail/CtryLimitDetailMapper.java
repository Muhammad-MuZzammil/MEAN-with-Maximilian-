package com.corrtec.core.limits.ctrylimitsetup.ctrylimitdetail;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CtryLimitDetailMapper {

	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="ctryCode",source="ctryLimitModel.countryModel.ctryCode")
	@Mapping(target="ctryName",source="ctryLimitModel.countryModel.ctryName")
	@Mapping(target="mtgAmtCv",source="ctryLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	@Mapping(target="borrowAmtCV",source="ctryLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="ctryLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="ctryLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="ctryLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	//@Mapping(target="hierarchyList",source="ctryLimitTypeInfoModel.hierarchyList")
	CtryLimitDetailGridDto CtryLimitDetailModelToCtryLimitDetailGridDto(final CtryLimitDetailUVModel ctryLimitDetailModel);
	List<CtryLimitDetailGridDto> CtryLimitDetailUVModelToCtryLimitDetailGridDtos(final Iterable<CtryLimitDetailUVModel> ctryLimitDetailModel);
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="ctryCode",source="ctryLimitModel.countryModel.ctryCode")
	@Mapping(target="ctryName",source="ctryLimitModel.countryModel.ctryName")
	//----
	@Mapping(target="displayName",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.displayName")
	@Mapping(target="groupName",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.groupName")
	@Mapping(target="sortOrder",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrder")
	@Mapping(target="sortOrderIndex",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrderIndex")
	@Mapping(target="hierarchyList",source="ctryLimitTypeInfoModel.hierarchyList")
	
	@Mapping(target="mtgAmtCv",source="ctryLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	@Mapping(target="borrowAmtCV",source="ctryLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="ctryLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="ctryLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="ctryLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	CtryLimitDetailDto CtryLimitDetailUVModelToCtryLimitDetailDto(final CtryLimitDetailUVModel ctryLimitDetailModel);
	List<CtryLimitDetailDto> CtryLimitDetailUVModelToCtryLimitDetailDtos(final Iterable<CtryLimitDetailUVModel> ctryLimitDetailModel);
	
	
	
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="mtgAmtCv",source="ctryLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="ctryLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="ctryLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="ctryLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	@Mapping(target="hierarchyList",source="ctryLimitTypeInfoModel.hierarchyList")
	CtryLimitDetailModel CtryLimitDetailUVModelToCtryLimitDetailModel(final CtryLimitDetailUVModel ctryLimitDetailUVModel);
	List<CtryLimitDetailModel> CtryLimitDetailUVModelToCtryLimitDetailModels(final Iterable<CtryLimitDetailUVModel> ctryLimitDetailUVModel);
	

	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
//	@Mapping(target="ccySysSeq",source="ctryLimitTypeInfoModel.ccySysSeq")
//	@Mapping(target="ccyCode",source="ctryLimitTypeInfoModel.currencyModel.ccyCode")
	//@Mapping(target="ccyName",source="ctryLimitTypeInfoModel.currencyModel.ccyName")
	//@Mapping(target="avgRate",source="ctryLimitTypeInfoModel.currencyModel.avgRate")
//	@Mapping(target="displayName",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.displayName")
//	@Mapping(target="groupName",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.groupName")
	@Mapping(target="sortOrder",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrder")
	@Mapping(target="sortOrderIndex",source="ctryLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrderIndex")
	//@Mapping(target="hierarchyList",source="ctryLimitTypeInfoModel.hierarchyList")
	CtryLimitDetailLookupDto CtryLimitDetailModelToCtryLimitDetailLookupDto(final CtryLimitDetailModel ctryLimitDetailModel);
	List<CtryLimitDetailLookupDto> CtryLimitDetailModelToCtryLimitDetailLookupDtos(final Iterable<CtryLimitDetailModel> ctryLimitDetailModel);
	
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	CtryLimitDetailUVModel CtryLimitDetailModelToCtryLimitDetailUVModel(final CtryLimitDetailModel ctryLimitDetailModel);
	List<CtryLimitDetailUVModel> CtryLimitDetailModelToCtryLimitDetailUVModels(final Iterable<CtryLimitDetailModel> ctryLimitDetailModel);
	
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	CtryLimitDetailUVModel CtryLimitDetailDtoToCtryLimitDetailUVModel(final CtryLimitDetailDto ctryLimitDetailDto);
	List<CtryLimitDetailUVModel> CtryLimitDetailDtoToCtryLimitDetailUVModels(final Iterable<CtryLimitDetailDto> ctryLimitDetailDto);
	
	
	
	@AfterMapping
	default void setLimitKeys(@MappingTarget CtryLimitDetailUVModel ctryLimitDetailUVModel, CtryLimitDetailDto  ctryLimitDetailDto)
	{
		
		System.out.println("is tenor = " + ctryLimitDetailDto.getIsTenor());
		if 	(ctryLimitDetailDto.getIsTenor()== 0)
		{
		
//		ctryLimitDetailUVModel.setLmtName(ctryLimitDetailDto.getTenorDigit()+ ctryLimitDetailDto.getTenorCalender());
//		ctryLimitDetailUVModel.setLmtKey(ctryLimitDetailDto.getTenorValue().toString());
//		ctryLimitDetailUVModel.setCodeValue(ctryLimitDetailUVModel.getCodeValue()+","+ctryLimitDetailUVModel.getLmtKey());
//		ctryLimitDetailUVModel.setCodeValueDesc(ctryLimitDetailUVModel.getCodeValueDesc()+","+ctryLimitDetailUVModel.getLmtName());
		}
		else
		{
			
			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			//.System.out.println("date = " + sdf.format(ctryLimitDetailDto.getTenorDate()));
			//System.out.println(sdf.format(cbLimitDetailDto.getTenorDate()));
			ctryLimitDetailUVModel.setLmtName(sdf.format(ctryLimitDetailDto.getTenorDate()));
			ctryLimitDetailUVModel.setTenorDate(sdf.format(ctryLimitDetailDto.getTenorDate()));
			//ctryLimitDetailUVModel.setTenorExpiaryDate(sdf.format(ctryLimitDetailDto.getTenorDate()));
			
			//ctryLimitDetailUVModel.setLmtName(ctryLimitDetailDto.getTenorDate().toString());
			ctryLimitDetailUVModel.setLmtKey(ctryLimitDetailDto.getTenorValue().toString());
			ctryLimitDetailUVModel.setCodeValue(ctryLimitDetailDto.getCodeValue()+","+ctryLimitDetailUVModel.getLmtKey());
			ctryLimitDetailUVModel.setCodeValueDesc(ctryLimitDetailDto.getCodeValueDesc()+","+ctryLimitDetailDto.getTenorValue()+ "D");
			
			ctryLimitDetailUVModel.setIsTemp(1);
			

		}
//		System.out.println("inside setlimitleys");
//		System.out.println("+++++++++++"+ctryLimitDetailDto.getCode());
//		System.out.println("+++++++++++"+ctryLimitDetailDto.getCodeValue());
//		System.out.println("+++++++++++"+ctryLimitDetailDto.getCodeValueDesc());
//		System.out.println("+++++++++++"+ctryLimitDetailDto.getCodeValueSysSeq());
//		System.out.println("+++++++++++"+ctryLimitDetailDto.getHierarchyList());	
		
	}
	
	
	@AfterMapping
	default void reSetLimitKeys(@MappingTarget CtryLimitDetailDto  ctryLimitDetailDto,CtryLimitDetailUVModel ctryLimitDetailUVModel)
	{
		if(ctryLimitDetailUVModel.getLmtEntitySysSeq().equals(Long.parseLong("100")) )
		{
			char c = ctryLimitDetailUVModel.getLmtName().charAt(ctryLimitDetailUVModel.getLmtName().length()-1);
			if(c == 'Y' || c == 'y' || c == 'M' || c == 'm' || c == 'D' || c == 'd' )
			{
				ctryLimitDetailDto.setTenorValue( Long.parseLong(ctryLimitDetailUVModel.getLmtKey()));
				ctryLimitDetailDto.setTenorDigit( Long.parseLong(ctryLimitDetailUVModel.getLmtName().substring(0, ctryLimitDetailUVModel.getLmtName().length()-1)) );
				ctryLimitDetailDto.setTenorCalender( (ctryLimitDetailUVModel.getLmtName().substring(ctryLimitDetailUVModel.getLmtName().length()-1,ctryLimitDetailUVModel.getLmtName().length()) ) );
				ctryLimitDetailDto.setIsTenor(1);
			}
			else
			{
				//ctryLimitDetailDto.setTenorDate( Date.valueOf(ctryLimitDetailUVModel.getLmtName()));
				
				String[] s = ctryLimitDetailUVModel.getLmtName().split("/");
				//System.out.println((s[2]+s[0]+s[1]));
				ctryLimitDetailDto.setTenorDate(Date.valueOf(s[2]+"-"+s[0]+"-"+s[1]));
				ctryLimitDetailDto.setTenorValue( Long.parseLong(ctryLimitDetailUVModel.getLmtKey()));
				ctryLimitDetailDto.setIsTenor(1);
				ctryLimitDetailUVModel.setIsTemp(1);
			}
				
				
			

			
			ctryLimitDetailDto.setCode( ctryLimitDetailUVModel.getCode().substring(0,ctryLimitDetailUVModel.getCode().lastIndexOf(',')));
			ctryLimitDetailDto.setCodeValue( ctryLimitDetailUVModel.getCodeValue().substring(0,ctryLimitDetailUVModel.getCodeValue().lastIndexOf(',')));
			ctryLimitDetailDto.setCodeValueDesc( ctryLimitDetailUVModel.getCodeValueDesc().substring(0,ctryLimitDetailUVModel.getCodeValueDesc().lastIndexOf(',')));
			//ctryLimitDetailDto.setCodeValueSysSeq( ctryLimitDetailUVModel.getCodeValueSysSeq().substring(0,ctryLimitDetailUVModel.getCodeValueSysSeq().lastIndexOf(',')));
			
			
		}
		
		if(ctryLimitDetailDto.getCode().contains(","))
		{
			ctryLimitDetailDto.setGroupName(ctryLimitDetailDto.getGroupName() + " -" + ctryLimitDetailDto.getCodeValueDesc().substring( ( ctryLimitDetailDto.getCodeValueDesc().lastIndexOf(',') + 1 ),ctryLimitDetailDto.getCodeValueDesc().length())) ;
			
		}		
		
		
		
		
	}
	
	
	
	
	
	
}
