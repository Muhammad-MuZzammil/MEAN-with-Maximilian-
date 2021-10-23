package com.corrtec.corrrisk.slac;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.limits.cblimit.CBLimitMapper;
import com.corrtec.core.limits.cblimit.CBLimitRepository;
import com.corrtec.core.limits.cblimit.CBLimitUVRepository;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVService;
import com.corrtec.core.limits.cblimittypeinfo.CBLimitTypeInfoService;
import com.corrtec.core.setup.counterparty.CounterPartyService;
import com.corrtec.core.setup.currency.CurrencyService;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transaction.TransactionService;
@Service
public class SLACService {

	@Autowired
	TransactionRepository transRepository;
	TransactionService transService;
	
	@Autowired
	public SLACService(TransactionRepository transRepository, TransactionService transService)
	{
		this.transRepository = transRepository;
		this.transService = transService;
		
	}
	
	  ////////////////////////////////////////////////////////////////////
		/////////////////////START SLAC WORK////////////////////////////////
		////////////////////////////////////////////////////////////////////
		@Transactional(propagation = Propagation.NOT_SUPPORTED)
		public List<TransLACDto> getSLAC(OpSLACParamObject slacParamObject) {
			
			long siteID = slacParamObject.getSiteID();
			Integer actorType = slacParamObject.getActorType();
			long actorCode =  slacParamObject.getActorCode();
			String limitTypeList = slacParamObject.getLimitTypeList();
  
			Integer isShowRelatedActors = slacParamObject.getIsShowRelatedActors();
			Long portfolioSysSeq = slacParamObject.getPortfolioSysSeq();
			Long isShowOnlyAvailable = slacParamObject.getIsShowOnlyAvailable(); 
			double amount = slacParamObject.getAmount();
			Date expectedMaturityDate = slacParamObject.getExpectedMaturityDate();
			long agreementSysSeq = slacParamObject.getAgreementSysSeq();
			String uwSysSeq = slacParamObject.getUwSysSeq();

			
			 long leSysSeq = 0;
		     long cpSysSeq = 0;
		     long custSysSeq = 0;
		 
		     Long pcpSysSeq = (long)0;
		     long dcrSysSeq = 0;
		     Long icrSysSeq = (long)0;
		     Long icr2SysSeq = (long)0;
			
		     if(isShowOnlyAvailable == null)
		    	 isShowOnlyAvailable = (long)0;
			 if(uwSysSeq == null)
				 uwSysSeq = "0";
			 if(isShowRelatedActors == null)
				 isShowRelatedActors = (Integer)0;
		     
			if (actorType == 1020)/*WHEN CALL FOR COUNTER PARTY*/
			{
			     CPViewMoreDetailDto trxCPViewMoreDetailDto = transService.getCPViewMoreDetail(actorCode,siteID);
			
				if (trxCPViewMoreDetailDto == null )
			 	    System.out.println("DTO IS NULL");
			    else
				    System.out.println("DTO IS NOT NULL");	
			
			     leSysSeq = trxCPViewMoreDetailDto.getLeSysSeq();
			     cpSysSeq = trxCPViewMoreDetailDto.getCpSysSeq();
			     custSysSeq = trxCPViewMoreDetailDto.getCustSysSeq();
			 
			     pcpSysSeq = trxCPViewMoreDetailDto.getPcpSysSeq();
			     dcrSysSeq = trxCPViewMoreDetailDto.getDcrSysSeq();
			     icrSysSeq = trxCPViewMoreDetailDto.getIcrSysSeq();
			     icr2SysSeq = trxCPViewMoreDetailDto.getIcr2SysSeq();
			
			     System.out.println("limitTypeList "+ limitTypeList);
			     System.out.println("leSysSeq " + leSysSeq);
			     System.out.println("cpSysSeq " + cpSysSeq);
			     System.out.println("custSysSeq " + custSysSeq);
			     System.out.println("pcpSysSeq " + pcpSysSeq);
			     System.out.println("dcrSysSeq " + dcrSysSeq);
			     System.out.println("icrSysSeq " + icrSysSeq);
			     System.out.println("icr2SysSeq " + icr2SysSeq);
			     System.out.println("actorType " + actorType);
			     System.out.println("actorCode " + actorCode);
			     System.out.println("portfolioSysSeq " + portfolioSysSeq);
			     System.out.println("isShowRelatedActors " + isShowRelatedActors);
			     System.out.println("agreementSysSeq " + agreementSysSeq);
			     System.out.println("uwSysSeq " + uwSysSeq);
			     System.out.println("amount " + amount);
			     /////avoiding query crashing...
			     if(pcpSysSeq == null)
			    	 pcpSysSeq = (long)0;
			     if(icrSysSeq == null)
			    	 icrSysSeq = (long)0;
			     if(icr2SysSeq == null)
			    	 icr2SysSeq = (long)0;
			     if(portfolioSysSeq == null)
			    	 portfolioSysSeq = (long)0;

			     /*TO REVIEW BY GD*/
			     List<TransLACDto> slacDto1;
			     slacDto1 = transRepository.getSLAC(custSysSeq,cpSysSeq,pcpSysSeq,dcrSysSeq,icrSysSeq,icr2SysSeq,portfolioSysSeq,isShowOnlyAvailable,agreementSysSeq,uwSysSeq,expectedMaturityDate,actorType,isShowRelatedActors,limitTypeList, amount);
			     List<TransLACDto> slacDto2;
			     slacDto2 = transRepository.getSLAC2(custSysSeq,cpSysSeq,pcpSysSeq,dcrSysSeq,icrSysSeq,icr2SysSeq,portfolioSysSeq,isShowOnlyAvailable,agreementSysSeq,uwSysSeq,expectedMaturityDate,actorType,isShowRelatedActors,limitTypeList, amount); 
			     slacDto2.addAll(slacDto1);
			     
			     return slacDto2;
			}
			else
			{
			    //////avoiding query crashing...
				custSysSeq = 0;
				cpSysSeq = 0;
				pcpSysSeq = (long)0;
				dcrSysSeq = actorCode;
				icrSysSeq = (long)0;
				icr2SysSeq = (long)0;
				
				 System.out.println("limitTypeList "+ limitTypeList);
			     System.out.println("leSysSeq " + leSysSeq);
			     System.out.println("cpSysSeq " + cpSysSeq);
			     System.out.println("custSysSeq " + custSysSeq);
			     System.out.println("pcpSysSeq " + pcpSysSeq);
			     System.out.println("dcrSysSeq " + dcrSysSeq);
			     System.out.println("icrSysSeq " + icrSysSeq);
			     System.out.println("icr2SysSeq " + icr2SysSeq);
			     System.out.println("actorType " + actorType);
			     System.out.println("actorCode " + actorCode);
			     System.out.println("portfolioSysSeq " + portfolioSysSeq);
			     System.out.println("isShowRelatedActors " + isShowRelatedActors);
			     System.out.println("agreementSysSeq " + agreementSysSeq);
			     System.out.println("uwSysSeq " + uwSysSeq);
			     System.out.println("amount " + amount);
			     /*TO REVIEW BY GD*/
			     List<TransLACDto> slacDto11;
			     slacDto11 = transRepository.getSLAC(custSysSeq,cpSysSeq,pcpSysSeq,dcrSysSeq,icrSysSeq,icr2SysSeq,portfolioSysSeq,isShowOnlyAvailable,agreementSysSeq,uwSysSeq,expectedMaturityDate,actorType,isShowRelatedActors,limitTypeList,amount);
			     List<TransLACDto> slacDto22;
			     slacDto22 = transRepository.getSLAC2(custSysSeq,cpSysSeq,pcpSysSeq,dcrSysSeq,icrSysSeq,icr2SysSeq,portfolioSysSeq,isShowOnlyAvailable,agreementSysSeq,uwSysSeq,expectedMaturityDate,actorType,isShowRelatedActors,limitTypeList,amount); 
			     slacDto22.addAll(slacDto11);
			     return slacDto22;
				
			}
		}
		//////////////////////END SLAC WORK/////////////////////////////////

		  ////////////////////////////////////////////////////////////////////
			/////////////////////START SLAC COMMITTED LIMIT  WORK////////////////////////////////
			////////////////////////////////////////////////////////////////////
			@Transactional(propagation = Propagation.NOT_SUPPORTED)
			public List<DealAllCommentRestrictionDto> getSLACDealLimitCommentRestriction(OpSLACParamObject slacParamObject) {
				
				long siteID = slacParamObject.getSiteID();
				Integer actorType = slacParamObject.getActorType();
				long actorCode =  slacParamObject.getActorCode();
				String limitTypeList = slacParamObject.getLimitTypeList();
	  
				Integer isShowRelatedActors = slacParamObject.getIsShowRelatedActors();
				Long portfolioSysSeq = slacParamObject.getPortfolioSysSeq();
				Long isShowOnlyAvailable = slacParamObject.getIsShowOnlyAvailable(); 
				double amount = slacParamObject.getAmount();
				Date expectedMaturityDate = slacParamObject.getExpectedMaturityDate();
				long agreementSysSeq = slacParamObject.getAgreementSysSeq();
				String uwSysSeq = slacParamObject.getUwSysSeq();

				
				 long leSysSeq = 0;
			     long cpSysSeq = 0;
			     long custSysSeq = 0;
			 
			     Long pcpSysSeq = (long)0;
			     long dcrSysSeq = 0;
			     Long icrSysSeq = (long)0;
			     Long icr2SysSeq = (long)0;
				
			     if(isShowOnlyAvailable == null)
			    	 isShowOnlyAvailable = (long)0;
				 if(uwSysSeq == null)
					 uwSysSeq = "0";
				 if(isShowRelatedActors == null)
					 isShowRelatedActors = (Integer)0;
			     
				if (actorType == 1020)/*WHEN CALL FOR COUNTER PARTY*/
				{
				     CPViewMoreDetailDto trxCPViewMoreDetailDto = transService.getCPViewMoreDetail(actorCode,siteID);
				
					if (trxCPViewMoreDetailDto == null )
				 	    System.out.println("DTO IS NULL");
				    else
					    System.out.println("DTO IS NOT NULL");	
				
				     leSysSeq = trxCPViewMoreDetailDto.getLeSysSeq();
				     cpSysSeq = trxCPViewMoreDetailDto.getCpSysSeq();
				     custSysSeq = trxCPViewMoreDetailDto.getCustSysSeq();
				 
				     pcpSysSeq = trxCPViewMoreDetailDto.getPcpSysSeq();
				     dcrSysSeq = trxCPViewMoreDetailDto.getDcrSysSeq();
				     icrSysSeq = trxCPViewMoreDetailDto.getIcrSysSeq();
				     icr2SysSeq = trxCPViewMoreDetailDto.getIcr2SysSeq();
				
				     System.out.println("limitTypeList "+ limitTypeList);
				     System.out.println("leSysSeq " + leSysSeq);
				     System.out.println("cpSysSeq " + cpSysSeq);
				     System.out.println("custSysSeq " + custSysSeq);
				     System.out.println("pcpSysSeq " + pcpSysSeq);
				     System.out.println("dcrSysSeq " + dcrSysSeq);
				     System.out.println("icrSysSeq " + icrSysSeq);
				     System.out.println("icr2SysSeq " + icr2SysSeq);
				     System.out.println("actorType " + actorType);
				     System.out.println("actorCode " + actorCode);
				     System.out.println("portfolioSysSeq " + portfolioSysSeq);
				     System.out.println("isShowRelatedActors " + isShowRelatedActors);
				     System.out.println("agreementSysSeq " + agreementSysSeq);
				     System.out.println("uwSysSeq " + uwSysSeq);
				     System.out.println("amount " + amount);
				     /////avoiding query crashing...
				     if(pcpSysSeq == null)
				    	 pcpSysSeq = (long)0;
				     if(icrSysSeq == null)
				    	 icrSysSeq = (long)0;
				     if(icr2SysSeq == null)
				    	 icr2SysSeq = (long)0;
				     if(portfolioSysSeq == null)
				    	 portfolioSysSeq = (long)0;

				     /*TO REVIEW BY GD*/
				     List<DealAllCommentRestrictionDto> slacDtoLimit1;
				     slacDtoLimit1 = transRepository.getSLACDealLimitCommentRestriction1(custSysSeq,cpSysSeq,pcpSysSeq,dcrSysSeq,actorType,isShowRelatedActors);
				     List<DealAllCommentRestrictionDto> slacDtoLimit2;
				     slacDtoLimit2 = transRepository.getSLACDealLimitCommentRestriction2(dcrSysSeq,icrSysSeq,icr2SysSeq,actorType,isShowRelatedActors);
				     slacDtoLimit2.addAll(slacDtoLimit1);
				     
				     return slacDtoLimit2;
				}
				else
				{
				    //////avoiding query crashing...
					custSysSeq = 0;
					cpSysSeq = 0;
					pcpSysSeq = (long)0;
					dcrSysSeq = actorCode;
					icrSysSeq = (long)0;
					icr2SysSeq = (long)0;
					
				     System.out.println("leSysSeq " + leSysSeq);
				     System.out.println("cpSysSeq " + cpSysSeq);
				     System.out.println("custSysSeq " + custSysSeq);
				     System.out.println("pcpSysSeq " + pcpSysSeq);
				     System.out.println("dcrSysSeq " + dcrSysSeq);
				     System.out.println("icrSysSeq " + icrSysSeq);
				     System.out.println("icr2SysSeq " + icr2SysSeq);
				     System.out.println("actorType " + actorType);
				     System.out.println("actorCode " + actorCode);
				     System.out.println("portfolioSysSeq " + portfolioSysSeq);
				     System.out.println("isShowRelatedActors " + isShowRelatedActors);
				     System.out.println("agreementSysSeq " + agreementSysSeq);
				     System.out.println("uwSysSeq " + uwSysSeq);
				     System.out.println("amount " + amount);
				     /*TO REVIEW BY GD*/
				     /*TO REVIEW BY GD*/
				     List<DealAllCommentRestrictionDto> slacDtoLimit11;
				     slacDtoLimit11 = transRepository.getSLACDealLimitCommentRestriction1(custSysSeq,cpSysSeq,pcpSysSeq,dcrSysSeq,actorType,isShowRelatedActors);
				     List<DealAllCommentRestrictionDto> slacDtoLimit22;
				     slacDtoLimit22 = transRepository.getSLACDealLimitCommentRestriction2(dcrSysSeq,icrSysSeq,icr2SysSeq,actorType,isShowRelatedActors);
				     slacDtoLimit22.addAll(slacDtoLimit11);
				     
				     return slacDtoLimit22;					
				}
			}
			//////////////////////END SLAC WORK/////////////////////////////////


}
