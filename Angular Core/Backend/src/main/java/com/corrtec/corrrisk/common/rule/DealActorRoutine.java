package com.corrtec.corrrisk.common.rule;

import java.util.ArrayList;
import java.util.List;

import com.corrtec.core.configuration.businessPolicy.dealActor.SysDealActorModel;
import com.corrtec.corrrisk.common.ConstActorType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumIncidentalDealIndicator;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;

public class DealActorRoutine {
	
	/**
	 * 
	 * @param dealActorsModel
	 * @param daadDealInfoDto
	 * @return
	 */
	  
	
	public static List<SysDealActorModel> executeRule(List<SysDealActorModel> dealActorsModel,DAADealInfoDto daadDealInfoDto)
	{
		
		List<SysDealActorModel> copyDealActorsModels = new ArrayList<>();
		for(SysDealActorModel row : dealActorsModel) {
			copyDealActorsModels.add(new SysDealActorModel(row));
		}
		
		copyDealActorsModels.forEach(t->{
			t.setIsBlockLimit(executeRule(t,daadDealInfoDto));	
		});
		return copyDealActorsModels;
	}
	
	 
	public static byte executeRule(SysDealActorModel dealActorsModel,DAADealInfoDto daadDealInfoDto)
	{
		
//		if(true)
//			return 1;
//		
		//System.out.println("shahid Ali inside Dealactor routine");
		//System.out.println("DealActorModelinfo: " + dealActorsModel.getDealTypeSysSeq() + "-- " +dealActorsModel.getActorTypeSysSeq() );
		if(dealActorsModel.getDealActorRule()== null)
		{
			return    dealActorsModel.getIsBlockLimit();
		}
		
		
		switch((int) dealActorsModel.getDealTypeSysSeq()){
		
		case ConstDealType.T ://Transaction
			switch((int) dealActorsModel.getActorTypeSysSeq()) {
			 
			case ConstActorType.C: //C 
			
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CP: //CP
					return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CUST: //CUST
			case ConstActorType.PCP: //PCP
				switch( (dealActorsModel.getDealActorRule().intValue() ) ) {
					case 1:
						if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
							return  dealActorsModel.getIsBlockLimit();
						else
							return 0;
				}
//			case 4: //PCP
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
				
			case ConstActorType.DCR: //DCR
			case ConstActorType.ICR: //ICR
			case ConstActorType.ICR2: //ICR2
				switch( (dealActorsModel.getDealActorRule().intValue() ) ) {
				case 2:
					
					if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator() || daadDealInfoDto.getIncidentalDealIndicator() == (int)EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())
						return  dealActorsModel.getIsBlockLimit();
					else
						return 0;
				}
				
	
//			case ConstActorType.ICR: //ICR
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
//	
//			case ConstActorType.ICR2: //ICR2
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;

			case ConstActorType.GCP: //GCP
				return  dealActorsModel.getIsBlockLimit();			
				
			case ConstActorType.GCUST: //GCUST:
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.GPCP: //GPCP
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GDCR: //GDCR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR: //GICR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR2: //GICR2
				return  dealActorsModel.getIsBlockLimit();
				
			}
			return 0;
		case ConstDealType.TA://Transaction Amendment
			switch((int)dealActorsModel.getActorTypeSysSeq()) {
			 
			case ConstActorType.C: //C 
			
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CP: //CP
					return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CUST: //CUST
			case ConstActorType.PCP: //PCP
				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
					return  dealActorsModel.getIsBlockLimit();
				else
					return 0;
				
//			case 4: //PCP
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator()== (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
				
			case ConstActorType.DCR: //DCR
			case ConstActorType.ICR: //ICR
			case ConstActorType.ICR2: //ICR2
				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
					return  dealActorsModel.getIsBlockLimit();
				else
					return 0; 
	
//			case 6: //ICR
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
//	
//			case 7: //ICR2
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;

			case ConstActorType.GCP: //GCP
				return  dealActorsModel.getIsBlockLimit();			
				
			case ConstActorType.GCUST: //GCUST:
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.GPCP: //GPCP
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GDCR: //GDCR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR: //GICR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR2: //GICR2
				return  dealActorsModel.getIsBlockLimit();
				
			}
			
			return 0;
		case ConstDealType.PB://ParticipationBought
			switch((int)dealActorsModel.getActorTypeSysSeq()) {
			 
			case ConstActorType.C: //C 
			
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CP: //CP
					return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CUST: //CUST
			case ConstActorType.PCP: //PCP
				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
					return  dealActorsModel.getIsBlockLimit();
				else
					return 0;
				
//			case 4: //PCP
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
				
			case ConstActorType.DCR: //DCR
			case ConstActorType.ICR: //ICR
			case ConstActorType.ICR2: //ICR2
				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
					return  dealActorsModel.getIsBlockLimit();
				else
					return 0;
	
//			case 6: //ICR
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.ggetIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
//	
//			case 7: //ICR2
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;

			case ConstActorType.GCP: //GCP
				return  dealActorsModel.getIsBlockLimit();			
				
			case ConstActorType.GCUST: //GCUST:
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.GPCP: //GPCP
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GDCR: //GDCR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR: //GICR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR2: //GICR2
				return  dealActorsModel.getIsBlockLimit();
				
			}
			
			break;
		case ConstDealType.PBA://ParticipationBought Amendment
			switch((int)dealActorsModel.getActorTypeSysSeq()) {
			 
			case ConstActorType.C: //C 
			
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CP: //CP
					return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CUST: //CUST
			case ConstActorType.PCP: //PCP
				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
					return  dealActorsModel.getIsBlockLimit();
				else
					return 0;
				
//			case 4: //PCP
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Customer.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
				
			case ConstActorType.DCR: //DCR
			case ConstActorType.ICR: //ICR
			case ConstActorType.ICR2: //ICR2
				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
					return  dealActorsModel.getIsBlockLimit();
				else
					return 0;
	
//			case 6: //ICR
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;
//	
//			case 7: //ICR2
//				if ( daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Comprehensive.getIncidentalDealIndicator()) || daadDealInfoDto.getIncidentalDealIndicator() == (int)(EnumIncidentalDealIndicator.Country.getIncidentalDealIndicator())  )
//					return  dealActorsModel.getIsBlockLimit();
//				else
//					return 0;

			case ConstActorType.GCP: //GCP
				return  dealActorsModel.getIsBlockLimit();			
				
			case ConstActorType.GCUST: //GCUST:
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.GPCP: //GPCP
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GDCR: //GDCR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR: //GICR
				return  dealActorsModel.getIsBlockLimit();
				
			case ConstActorType.GICR2: //GICR2
				return  dealActorsModel.getIsBlockLimit();
				
			}
			
			break;
		case ConstDealType.D://Distribution
			switch((int)dealActorsModel.getActorTypeSysSeq()) {
			 
			case ConstActorType.C: //C 
				
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CP: //CP
					return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CUST: //CUST
			case ConstActorType.PCP: //PCP
				return  dealActorsModel.getIsBlockLimit();
					
			case ConstActorType.DCR: //DCR
			case ConstActorType.ICR: //ICR
			case ConstActorType.ICR2: //ICR2
				return  dealActorsModel.getIsBlockLimit();
			}
			
			break;
			
		case ConstDealType.DA://Distribution Amendment
			switch((int)dealActorsModel.getActorTypeSysSeq()) {
			 
case ConstActorType.C: //C 
				
				return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CP: //CP
					return  dealActorsModel.getIsBlockLimit();

			case ConstActorType.CUST: //CUST
			case ConstActorType.PCP: //PCP
				return  dealActorsModel.getIsBlockLimit();
					
			case ConstActorType.DCR: //DCR
			case ConstActorType.ICR: //ICR
			case ConstActorType.ICR2: //ICR2
				return  dealActorsModel.getIsBlockLimit();
			}
			
			break;

	
		}
		return  dealActorsModel.getIsBlockLimit();
	}

}
