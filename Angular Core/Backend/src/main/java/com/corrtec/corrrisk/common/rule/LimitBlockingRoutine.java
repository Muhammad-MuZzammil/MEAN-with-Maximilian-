package com.corrtec.corrrisk.common.rule;

import com.corrtec.core.configuration.businessPolicy.limitBlockingRule.SysLimitBlockingRuleModel;
import com.corrtec.corrrisk.common.ConstActorType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumCustomerGroup;
import com.corrtec.corrrisk.common.enums.EnumSysField;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;


public class LimitBlockingRoutine {

	public static byte executeRule(SysLimitBlockingRuleModel limitBlockingRuleModel,DAADealInfoDto daadDealInfoDto)
	{
		
//		System.out.println("inside SysLimitBlockingRuleModel value " );
//		System.out.println(limitBlockingRuleModel.getRuleSysSeq() == null);
//		//System.out.println(limitBlockingRuleModel.getRuleSysSeq().equals(null));
//		System.out.println("values on switch: dealtype =" + daadDealInfoDto.getDealType() + " rule sysseq = " +limitBlockingRuleModel.getRuleSysSeq());
		
//		System.out.println(  "TransDCRCustomerGroup:"  + daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup));
//		System.out.println(  "TransDCRCustomerGroup:"  + daadDealInfoDto.getDealMap().get(EnumSysField.TransICRCustomerGroup));
//		System.out.println(  "TransDCRCustomerGroup:"  + daadDealInfoDto.getDealMap().get(EnumSysField.TransICR2CustomerGroup));
//		
//		System.out.println("customer sysseq enum" + EnumCustomerGroup.SC.getCustomerGroupSysSeq());
		if( limitBlockingRuleModel.getRuleSysSeq() == null) return 1;
		
		switch((int)daadDealInfoDto.getDealType())
		{
		case ConstDealType.T://T
		case ConstDealType.PB://PB
			switch((int) limitBlockingRuleModel.getActorTypeSysSeq()) {
			case ConstActorType.DCR://DCR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 1:

						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
							return 1;
						
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	

				}
				break;
			case ConstActorType.ICR://ICR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 2:

						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransICRCustomerGroup) ==  null)
							return 1;

						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransICRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	

				}
				break;
			case ConstActorType.ICR2://ICR2
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 3:

						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransICR2CustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransICR2CustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	

				}
				break;
			
			case ConstActorType.GDCR://GDCR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 1:
						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	
				}
				break;
				
			case ConstActorType.GICR://GICR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 1:
						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	
				}
				break;
			
			case ConstActorType.GICR2://GICR2
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
				case 1:
					// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
					//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
					if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
						return 1;
					if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
						return 1;	
				}
				break;		
			}
		
		case ConstDealType.TA://TA
		case ConstDealType.PBA://PBA
			switch((int) limitBlockingRuleModel.getActorTypeSysSeq()) {
			case ConstActorType.DCR://DCR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 2:
						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	
				}
				break;
			case ConstActorType.ICR://ICR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 2:
						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransICRCustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransICRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	
				}
				break;
			case ConstActorType.ICR2://ICR2
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 3:
						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransICR2CustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransICR2CustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	
				}
				break;
			
			case ConstActorType.GDCR://GDCR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 1:
						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	
				}
				break;
				
			case ConstActorType.GICR://GICR
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
					case 1:
						// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
						//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
						if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
							return 1;
						if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
							return 1;	
				}
				break;
			
			case ConstActorType.GICR2://GICR2
				switch(limitBlockingRuleModel.getRuleSysSeq().intValue()) {
				case 1:
					// this routine could only be called on special limit like soverign or third party from caller this code update is only a temp tix
					//todo: need to change here TransDCRCustomerGroup found null to resume error SHD_A return true
					if(daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup) ==  null)
						return 1;
					if ( daadDealInfoDto.getDealMap().get(EnumSysField.TransDCRCustomerGroup).equals(EnumCustomerGroup.SC.getCustomerGroupSysSeq()))
						return 1;	
				}
				break;		
			}

		}
		return 0;
		
	}
			

}

