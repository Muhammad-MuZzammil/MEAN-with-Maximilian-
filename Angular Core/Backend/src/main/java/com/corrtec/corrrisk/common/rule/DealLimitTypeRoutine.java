package com.corrtec.corrrisk.common.rule;

import com.corrtec.core.configuration.businessPolicy.deallimittype.SysDealLimitTypeModel;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;

public class DealLimitTypeRoutine {
	
	public static byte executeRule(SysDealLimitTypeModel dealLimitTypeModel,DAADealInfoDto daadDealInfoDto)
	{
			
	if(dealLimitTypeModel.getDealTypeRuleSysSeq()== (null)) return 1;
			
			switch((int)daadDealInfoDto.getDealType())
			{
			case 1://T
				switch(dealLimitTypeModel.getDealTypeRuleSysSeq().intValue()) {
						case 1:
							return 1;
					}
			case 2://TA
				switch(dealLimitTypeModel.getDealTypeRuleSysSeq().intValue()) {
						case 2:
							return 1;
					}
			}
			
			return 1;
	}
		
		
		
}	
	
	
	


