package com.corrtec.core.limits.cblimitdetail;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CBLimitDetailMapper {

	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="cbCode",source="cbLimitModel.counterPartyModel.cbcode")
	@Mapping(target="cbName",source="cbLimitModel.counterPartyModel.cbname")
	@Mapping(target="mtgAmtCv",source="cbLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	@Mapping(target="borrowAmtCV",source="cbLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="cbLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="cbLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="cbLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	CBLimitDetailGridDto CBLimitDetailModelToCBLimitDetailGridDto(final CBLimitDetailUVModel cbLimitDetailModel);
	List<CBLimitDetailGridDto> CBLimitDetailUVModelToCBLimitDetailGridDtos(final Iterable<CBLimitDetailUVModel> cbLimitDetailModel);
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="cbCode",source="cbLimitModel.counterPartyModel.cbcode")
	@Mapping(target="cbName",source="cbLimitModel.counterPartyModel.cbname")
	@Mapping(target="displayName",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.displayName")
	@Mapping(target="groupName",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.groupName")
	@Mapping(target="sortOrder",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrder")
	@Mapping(target="sortOrderIndex",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrderIndex")
	@Mapping(target="hierarchyList",source="cbLimitTypeInfoModel.hierarchyList")
	CBLimitDetailDto CBLimitDetailUVModelToCBLimitDetailDto(final CBLimitDetailUVModel cbLimitDetailModel);
	List<CBLimitDetailDto> CBLimitDetailUVModelToCBLimitDetailDtos(final Iterable<CBLimitDetailUVModel> cbLimitDetailModel);
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="mtgAmtCv",source="cbLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="cbLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="cbLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="cbLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	@Mapping(target="hierarchyList",source="cbLimitTypeInfoModel.hierarchyList")
	CBLimitDetailModel CBLimitDetailUVModelToCBLimitDetailModel(final CBLimitDetailUVModel cbLimitDetailUVModel);
	List<CBLimitDetailModel> CBLimitDetailUVModelToCBLimitDetailModels(final Iterable<CBLimitDetailUVModel> cbLimitDetailUVModel);
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="ccySysSeq",source="cbLimitTypeInfoModel.ccySysSeq")
	@Mapping(target="ccyCode",source="cbLimitTypeInfoModel.currencyModel.ccyCode")
	@Mapping(target="ccyName",source="cbLimitTypeInfoModel.currencyModel.ccyName")
	@Mapping(target="avgRate",source="cbLimitTypeInfoModel.currencyModel.avgRate")
	@Mapping(target="displayName",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.displayName")
	@Mapping(target="groupName",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.groupName")
	@Mapping(target="sortOrder",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrder")
	@Mapping(target="sortOrderIndex",source="cbLimitTypeInfoModel.sysLimittypeModel.limittypeDisplayModel.sortOrderIndex")
	CBLimitDetailLookupDto CBLimitDetailModelToCBLimitDetailLookupDto(final CBLimitDetailModel cbLimitDetailModel);
	List<CBLimitDetailLookupDto> CBLimitDetailModelToCBLimitDetailLookupDtos(final Iterable<CBLimitDetailModel> cbLimitDetailModel);
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	CBLimitDetailUVModel CBLimitDetailModelToCBLimitDetailUVModel(final CBLimitDetailModel cbLimitDetailModel);
	List<CBLimitDetailUVModel> CBLimitDetailModelToCBLimitDetailUVModels(final Iterable<CBLimitDetailModel> cbLimitDetailModel);
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	CBLimitDetailUVModel CBLimitDetailDtoToCBLimitDetailUVModel(final CBLimitDetailDto cbLimitDetailDto);
	List<CBLimitDetailUVModel> CBLimitDetailDtoToCBLimitDetailUVModels(final Iterable<CBLimitDetailDto> cbLimitDetailDto);
	
	@AfterMapping
	default void setLimitKeys(@MappingTarget CBLimitDetailUVModel cbLimitDetailUVModel, CBLimitDetailDto  cbLimitDetailDto)
	{
		
		System.out.println("Shahid Ali SetLimitKeys");
		//System.out.println("inside set limit keys");
		if 	(cbLimitDetailDto.getIsTenor()== 0)
		{
			//cbLimitDetailUVModel.setLmtName(cbLimitDetailDto.getTenorDigit()+ cbLimitDetailDto.getTenorCalender());
			//cbLimitDetailUVModel.setLmtKey(cbLimitDetailDto.getTenorValue().toString());
			//cbLimitDetailUVModel.setCodeValue(cbLimitDetailUVModel.getCodeValue()+","+cbLimitDetailUVModel.getLmtKey());
			//cbLimitDetailUVModel.setCodeValueDesc(cbLimitDetailUVModel.getCodeValueDesc()+","+cbLimitDetailUVModel.getLmtName());
		}
		else
		{
			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			
			//System.out.println(sdf.format(cbLimitDetailDto.getTenorDate()));
			cbLimitDetailUVModel.setLmtName(sdf.format(cbLimitDetailDto.getTenorDate()));
			cbLimitDetailUVModel.setTenorDate(sdf.format(cbLimitDetailDto.getTenorDate()));
			cbLimitDetailUVModel.setLmtKey(cbLimitDetailDto.getTenorValue().toString());
			cbLimitDetailUVModel.setCodeValue(cbLimitDetailUVModel.getCodeValue()+","+cbLimitDetailUVModel.getLmtKey());
			cbLimitDetailUVModel.setCodeValueDesc(cbLimitDetailUVModel.getCodeValueDesc()+","+cbLimitDetailDto.getTenorValue()+ "D");
			cbLimitDetailUVModel.setIsTemp(1);
	
		}
//		System.out.println("inside setlimitleys");
//		System.out.println("+++++++++++"+cbLimitDetailUVModel.getCode());
//		System.out.println("+++++++++++"+cbLimitDetailUVModel.getCodeValue());
//		System.out.println("+++++++++++"+cbLimitDetailUVModel.getCodeValueDesc());
//		System.out.println("+++++++++++"+cbLimitDetailUVModel.getCodeValueSysSeq());
//		System.out.println("+++++++++++"+cbLimitDetailUVModel.getHierarchyList());	
	}
	
	
	@AfterMapping
	default void reSetLimitKeys(@MappingTarget CBLimitDetailDto  cbLimitDetailDto,CBLimitDetailUVModel cbLimitDetailUVModel)
	{
		
		//System.out.println("Shahid Ali resetLimitKeys");
		//Author author = book.getAuthor();
        //bookDTO.setAuthor(author.getFirstName() + " " + author.getLastName());
		if(cbLimitDetailUVModel.getLmtEntitySysSeq().equals(Long.parseLong("100")) )
		{
			//System.out.println("crash before getting y m c d");
			char c = cbLimitDetailUVModel.getLmtName().charAt(cbLimitDetailUVModel.getLmtName().length()-1);
			//System.out.println("crash After getting y m c d");
			if(c == 'Y' || c == 'y' || c == 'M' || c == 'm' || c == 'D' || c == 'd' )
			{
				//System.out.println("crash for sys seq = " + cbLimitDetailUVModel.getSysSeq());
				//System.out.println("crash In if condition= " + c + "Lmt key =" +  cbLimitDetailUVModel.getLmtKey());
				cbLimitDetailDto.setTenorValue( Long.parseLong(cbLimitDetailUVModel.getLmtKey()));
				cbLimitDetailDto.setTenorDigit( Long.parseLong(cbLimitDetailUVModel.getLmtName().substring(0, cbLimitDetailUVModel.getLmtName().length()-1)) );
				cbLimitDetailDto.setTenorCalender( (cbLimitDetailUVModel.getLmtName().substring(cbLimitDetailUVModel.getLmtName().length()-1,cbLimitDetailUVModel.getLmtName().length()) ) );
				cbLimitDetailDto.setIsTenor(1);
			}
			else
			{
				//System.out.println("crash In else before date compare" );
				//System.out.println(cbLimitDetailUVModel.getLmtName());
				//our format is yyyy/mm/dd required is mm-dd--yy
				String[] s = cbLimitDetailUVModel.getLmtName().split("/");
				//System.out.println((s[2]+s[0]+s[1]));
				cbLimitDetailDto.setTenorDate(Date.valueOf(s[2]+"-"+s[0]+"-"+s[1]));
				cbLimitDetailDto.setTenorValue( Long.parseLong(cbLimitDetailUVModel.getLmtKey()));
				//cbLimitDetailDto.setTenorDate( LocalDateTime.parse(cbLimitDetailUVModel.getLmtName().toString() + " 00:00"));
//				try {
//					cbLimitDetailDto.setTenorDate( sdf.parse( cbLimitDetailUVModel.getLmtName() ));
//				} catch (ParseException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
				cbLimitDetailUVModel.setIsTemp(1);
				cbLimitDetailDto.setIsTenor(1);
			}
			
					
				
			
			//System.out.println("------->>>>>>>"+ cbLimitDetailUVModel.getCode()+ "  " + cbLimitDetailUVModel.getCode().lastIndexOf(',') );
			
			cbLimitDetailDto.setCode( cbLimitDetailUVModel.getCode().substring(0,cbLimitDetailUVModel.getCode().lastIndexOf(',')));
			cbLimitDetailDto.setCodeValue( cbLimitDetailUVModel.getCodeValue().substring(0,cbLimitDetailUVModel.getCodeValue().lastIndexOf(',')));
			cbLimitDetailDto.setCodeValueDesc( cbLimitDetailUVModel.getCodeValueDesc().substring(0,cbLimitDetailUVModel.getCodeValueDesc().lastIndexOf(',')));
			
			
		}
		

		if(cbLimitDetailDto.getCode().contains(","))
		{
			cbLimitDetailDto.setGroupName(cbLimitDetailDto.getGroupName() + " -" + cbLimitDetailDto.getCodeValueDesc().substring( ( cbLimitDetailDto.getCodeValueDesc().lastIndexOf(',') + 1 ),cbLimitDetailDto.getCodeValueDesc().length())) ;
			
		}		
		
	}
	
	
	
	
	
	
	
}
