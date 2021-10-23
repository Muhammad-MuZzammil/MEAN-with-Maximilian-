package com.corrtec.core.limits.portfoliolimitsetup.pflimitdetail;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Objects;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;




@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PortfolioLimitDetailMapper {


	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="portfolioCode",source="portfolioLimitModel.portfolioCode")
	@Mapping(target="portfolioName",source="portfolioLimitModel.portfolioName")
	//@Mapping(target="cummAlloc",source="portfolioLimitDetailModel.cummAlloc",defaultValue = "0.00")
	//@Mapping(target="cummAllocCV",source="portfolioLimitDetailModel.cummAllocCV",defaultValue = "0.00")
	//@Mapping(target="loanAmtCV",source="portfolioLimitDetailModel.loanAmtCV",defaultValue = "0.00")
	//@Mapping(target="nonCummAlloc",source="portfolioLimitDetailModel.nonCummAlloc",defaultValue = "0.00")
	//@Mapping(target="nonCummAllocCV",source="portfolioLimitDetailModel.nonCummAllocCV",defaultValue = "0.00")
	@Mapping(target="mtgAmtCv",source="portfolioLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	//@Mapping(target="borrowAmtCV",source="portfolioLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="portfolioLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="portfolioLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="portfolioLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	//@Mapping(target="totalAlloc",source="portfolioLimitDetailModel.totalAlloc",defaultValue = "0.00")
	//@Mapping(target="totalAllocCV",source="portfolioLimitDetailModel.totalAllocCV",defaultValue = "0.00")
	//@Mapping(target="tempAllocCV",source="portfolioLimitDetailModel.tempAllocCV",defaultValue = "0.00")
	PortfolioLimitDetailGridDto PortfolioLimitDetailModelToPortfolioLimitDetailGridDto(final PortfolioLimitDetailUVModel portfolioLimitDetailModel);
	List<PortfolioLimitDetailGridDto> PortfolioLimitDetailUVModelToPortfolioLimitDetailGridDtos(final Iterable<PortfolioLimitDetailUVModel> portfolioLimitDetailModel);
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	@Mapping(target="lmtEntityCode", source="sysLimitEntityModel.lmtEntityCode")
	@Mapping(target="lmtEntityName", source="sysLimitEntityModel.lmtEntityName")
	@Mapping(target="portfolioCode",source="portfolioLimitModel.portfolioCode")
	@Mapping(target="portfolioName",source="portfolioLimitModel.portfolioName")
	//----
	@Mapping(target="displayName",source="sysLimittypeModel.limittypeDisplayModel.displayName")
	@Mapping(target="groupName",source="sysLimittypeModel.limittypeDisplayModel.groupName")
	@Mapping(target="sortOrder",source="sysLimittypeModel.limittypeDisplayModel.sortOrder")
	//@Mapping(target="cummAlloc",source="portfolioLimitDetailModel.cummAlloc",defaultValue = "0.00")
	//@Mapping(target="cummAllocCV",source="portfolioLimitDetailModel.cummAllocCV",defaultValue = "0.00")
	//@Mapping(target="loanAmtCV",source="portfolioLimitDetailModel.loanAmtCV",defaultValue = "0.00")
	//@Mapping(target="nonCummAlloc",source="portfolioLimitDetailModel.nonCummAlloc",defaultValue = "0.00")
	//@Mapping(target="nonCummAllocCV",source="portfolioLimitDetailModel.nonCummAllocCV",defaultValue = "0.00")
	@Mapping(target="mtgAmtCv",source="portfolioLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	//@Mapping(target="borrowAmtCV",source="portfolioLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="portfolioLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="portfolioLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="portfolioLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	//@Mapping(target="totalAlloc",source="portfolioLimitDetailModel.totalAlloc",defaultValue = "0.00")
	//@Mapping(target="totalAllocCV",source="portfolioLimitDetailModel.totalAllocCV",defaultValue = "0.00")
	//@Mapping(target="tempAllocCV",source="portfolioLimitDetailModel.tempAllocCV",defaultValue = "0.00")
	//@Mapping(target="lmtKey",source="tenorValue" )
	//@Mapping(target="lmtName",expression= "java(source.getTenorDigit().toString() +  source.getTenorCalender())")
	PortfolioLimitDetailDto PortfolioLimitDetailUVModelToPortfolioLimitDetailDto(final PortfolioLimitDetailUVModel portfolioLimitDetailModel);
	List<PortfolioLimitDetailDto> PortfolioLimitDetailUVModelToPortfolioLimitDetailDtos(final Iterable<PortfolioLimitDetailUVModel> portfolioLimitDetailModel);
	
	
	
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	//@Mapping(target="cummAlloc",source="portfolioLimitDetailModel.cummAlloc",defaultValue = "0.00")
	//@Mapping(target="cummAllocCV",source="portfolioLimitDetailModel.cummAllocCV",defaultValue = "0.00")
	//@Mapping(target="loanAmtCV",source="portfolioLimitDetailModel.loanAmtCV",defaultValue = "0.00")
	//@Mapping(target="nonCummAlloc",source="portfolioLimitDetailModel.nonCummAlloc",defaultValue = "0.00")
	//@Mapping(target="nonCummAllocCV",source="portfolioLimitDetailModel.nonCummAllocCV",defaultValue = "0.00")
	@Mapping(target="mtgAmtCv",source="portfolioLimitDetailModel.mtgAmtCv",defaultValue = "0.00")
	//@Mapping(target="borrowAmtCV",source="portfolioLimitDetailModel.borrowAmtCV",defaultValue = "0.00")
	@Mapping(target="utlzAmtCV",source="portfolioLimitDetailModel.utlzAmtCV",defaultValue = "0.00")
	@Mapping(target="blkAmtCV",source="portfolioLimitDetailModel.blkAmtCV",defaultValue = "0.00")
	@Mapping(target="submitAmtCV",source="portfolioLimitDetailModel.submitAmtCV",defaultValue = "0.00")
	//@Mapping(target="totalAlloc",source="portfolioLimitDetailModel.totalAlloc",defaultValue = "0.00")
	//@Mapping(target="totalAllocCV",source="portfolioLimitDetailModel.totalAllocCV",defaultValue = "0.00")
	//@Mapping(target="tempAllocCV",source="portfolioLimitDetailModel.tempAllocCV",defaultValue = "0.00")
	PortfolioLimitDetailModel PortfolioLimitDetailUVModelToPortfolioLimitDetailModel(final PortfolioLimitDetailUVModel portfolioLimitDetailUVModel);
	List<PortfolioLimitDetailModel> PortfolioLimitDetailUVModelToPortfolioLimitDetailModels(final Iterable<PortfolioLimitDetailUVModel> portfolioLimitDetailUVModel);
	

	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
//	@Mapping(target="ccySysSeq",source="portfolioLimitModel.ccySysSeq")
//	@Mapping(target="ccyCode",source="portfolioLimitModel.currency.ccyCode")
//	@Mapping(target="ccyName",source="portfolioLimitModel.currency.ccyName")
//	@Mapping(target="displayName",source="sysLimittypeModel.limittypeDisplayModel.displayName")
	@Mapping(target="groupName",source="sysLimittypeModel.limittypeDisplayModel.groupName")
	@Mapping(target="sortOrder",source="sysLimittypeModel.limittypeDisplayModel.sortOrder")
	PortfolioLimitDetailLookupDto PortfolioLimitDetailModelToPortfolioLimitDetailLookupDto(final PortfolioLimitDetailModel portfolioLimitDetailModel);
	List<PortfolioLimitDetailLookupDto> PortfolioLimitDetailModelToPortfolioLimitDetailLookupDtos(final Iterable<PortfolioLimitDetailModel> portfolioLimitDetailModel);
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	PortfolioLimitDetailUVModel PortfolioLimitDetailModelToPortfolioLimitDetailUVModel(final PortfolioLimitDetailModel portfolioLimitDetailModel);
	List<PortfolioLimitDetailUVModel> PortfolioLimitDetailModelToPortfolioLimitDetailUVModels(final Iterable<PortfolioLimitDetailModel> portfolioLimitDetailModel);
	
	
	
	@Mapping(target="sysSeq",source="sysSeq",defaultValue = "0")
	PortfolioLimitDetailUVModel PortfolioLimitDetailDtoToPortfolioLimitDetailUVModel(final PortfolioLimitDetailDto portfolioLimitDetailDto);
	List<PortfolioLimitDetailUVModel> PortfolioLimitDetailDtoToPortfolioLimitDetailUVModels(final Iterable<PortfolioLimitDetailDto> portfolioLimitDetailDto);
	
@AfterMapping
	default void setLimitKeys(@MappingTarget PortfolioLimitDetailUVModel portfolioLimitDetailUVModel, PortfolioLimitDetailDto  portfolioLimitDetailDto)
	{
		//System.out.println("inside set limit keys");
		if 	(portfolioLimitDetailDto.getIsTenor()== 0)
		{
			//portfolioLimitDetailUVModel.setLmtName(portfolioLimitDetailDto.getTenorDigit()+ portfolioLimitDetailDto.getTenorCalender());
			//portfolioLimitDetailUVModel.setLmtKey(portfolioLimitDetailDto.getTenorValue().toString());
			//portfolioLimitDetailUVModel.setCodeValue(portfolioLimitDetailUVModel.getCodeValue()+","+portfolioLimitDetailUVModel.getLmtKey());
			//portfolioLimitDetailUVModel.setCodeValueDesc(portfolioLimitDetailUVModel.getCodeValueDesc()+","+portfolioLimitDetailUVModel.getLmtName());
		}
		else
		{
			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			
			//System.out.println(sdf.format(portfolioLimitDetailDto.getTenorDate()));
			portfolioLimitDetailUVModel.setLmtName(sdf.format(portfolioLimitDetailDto.getTenorDate()));
			portfolioLimitDetailUVModel.setTenorDate(sdf.format(portfolioLimitDetailDto.getTenorDate()));
			portfolioLimitDetailUVModel.setLmtKey(portfolioLimitDetailDto.getTenorValue().toString());
			portfolioLimitDetailUVModel.setCodeValue(portfolioLimitDetailUVModel.getCodeValue()+","+portfolioLimitDetailUVModel.getLmtKey());
			portfolioLimitDetailUVModel.setCodeValueDesc(portfolioLimitDetailUVModel.getCodeValueDesc()+","+portfolioLimitDetailDto.getTenorValue()+ "D");
		}
		//System.out.println("inside setLimitKeys");
		portfolioLimitDetailUVModel.setCodeValue((portfolioLimitDetailDto.getCodeValue().split(","))[0]);
		portfolioLimitDetailUVModel.setCodeValueDesc( (portfolioLimitDetailDto.getCodeValueDesc().split(","))[0] );
		portfolioLimitDetailUVModel.setCodeValueSysSeq( (portfolioLimitDetailDto.getCodeValueSysSeq().split(","))[0] );
//		System.out.println(portfolioLimitDetailUVModel.getCodeValue());
//		System.out.println(portfolioLimitDetailUVModel.getCodeValueDesc());
//		System.out.println(portfolioLimitDetailUVModel.getCodeValueSysSeq());
		
	}
	
	
	@AfterMapping
	default void reSetLimitKeys(@MappingTarget PortfolioLimitDetailDto  portfolioLimitDetailDto,PortfolioLimitDetailUVModel portfolioLimitDetailUVModel)
	{
		//Author author = book.getAuthor();
        //bookDTO.setAuthor(author.getFirstName() + " " + author.getLastName());
		if(portfolioLimitDetailUVModel.getLmtEntitySysSeq().equals(Long.parseLong("100")) )
		{
			//System.out.println("crash before getting y m c d");
			char c = portfolioLimitDetailUVModel.getLmtName().charAt(portfolioLimitDetailUVModel.getLmtName().length()-1);
			//System.out.println("crash After getting y m c d");
			if(c == 'Y' || c == 'y' || c == 'M' || c == 'm' || c == 'D' || c == 'd' )
			{
				//System.out.println("crash for sys seq = " + portfolioLimitDetailUVModel.getSysSeq());
				//System.out.println("crash In if condition= " + c + "Lmt key =" +  portfolioLimitDetailUVModel.getLmtKey());
				portfolioLimitDetailDto.setTenorValue( Long.parseLong(portfolioLimitDetailUVModel.getLmtKey()));
				portfolioLimitDetailDto.setTenorDigit( Long.parseLong(portfolioLimitDetailUVModel.getLmtName().substring(0, portfolioLimitDetailUVModel.getLmtName().length()-1)) );
				portfolioLimitDetailDto.setTenorCalender( (portfolioLimitDetailUVModel.getLmtName().substring(portfolioLimitDetailUVModel.getLmtName().length()-1,portfolioLimitDetailUVModel.getLmtName().length()) ) );
				portfolioLimitDetailDto.setIsTenor(1);
			}
			else
			{
				//System.out.println("crash In else before date compare" );
				//System.out.println(portfolioLimitDetailUVModel.getLmtName());
				//our format is yyyy/mm/dd required is mm-dd--yy
				String[] s = portfolioLimitDetailUVModel.getLmtName().split("/");
				//System.out.println((s[2]+s[0]+s[1]));
				portfolioLimitDetailDto.setTenorDate(Date.valueOf(s[2]+"-"+s[0]+"-"+s[1]));
				//portfolioLimitDetailDto.setTenorDate( LocalDateTime.parse(portfolioLimitDetailUVModel.getLmtName().toString() + " 00:00"));
//				try {
//					portfolioLimitDetailDto.setTenorDate( sdf.parse( portfolioLimitDetailUVModel.getLmtName() ));
//				} catch (ParseException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
				portfolioLimitDetailDto.setIsTenor(1);
			}
			
			
			
				
				
			
			//System.out.println("------->>>>>>>"+ portfolioLimitDetailUVModel.getCode()+ "  " + portfolioLimitDetailUVModel.getCode().lastIndexOf(',') );
			
//			if( Objects.isNull(portfolioLimitDetailDto.getSysSeq())  )
//			{
//				System.out.println("inside reSetLimitKeys");
//				portfolioLimitDetailDto.setCodeValue((portfolioLimitDetailUVModel.getCodeValue().split(","))[0]);
//				portfolioLimitDetailDto.setCodeValueDesc( (portfolioLimitDetailUVModel.getCodeValueDesc().split(","))[0] );
//				portfolioLimitDetailDto.setCodeValueSysSeq( (portfolioLimitDetailUVModel.getCodeValueSysSeq().split(","))[0] );
//				System.out.println(portfolioLimitDetailUVModel.getCodeValue());
//				System.out.println(portfolioLimitDetailUVModel.getCodeValueDesc());
//				System.out.println(portfolioLimitDetailUVModel.getCodeValueSysSeq());
//			}
//			else
			{
			portfolioLimitDetailDto.setCode( portfolioLimitDetailUVModel.getCode().substring(0,portfolioLimitDetailUVModel.getCode().lastIndexOf(',')));
			portfolioLimitDetailDto.setCodeValue( portfolioLimitDetailUVModel.getCodeValue().substring(0,portfolioLimitDetailUVModel.getCodeValue().lastIndexOf(',')));
			portfolioLimitDetailDto.setCodeValueDesc( portfolioLimitDetailUVModel.getCodeValueDesc().substring(0,portfolioLimitDetailUVModel.getCodeValueDesc().lastIndexOf(',')));
			}
			
			
		}
	}
	
	
}
