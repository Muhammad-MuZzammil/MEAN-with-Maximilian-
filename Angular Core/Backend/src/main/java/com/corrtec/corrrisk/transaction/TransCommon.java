package com.corrtec.corrrisk.transaction;

import com.corrtec.corrrisk.common.enums.EnumSysField;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;

public class TransCommon {
	
	public void fillTransDealInfoMap(DAADealInfoDto DaaDealInfoDto,TransactionModel transModel) {
		
		
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransCP, transModel.getCpSysSeq() );
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransCUST, transModel.getCustSysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransPCP, transModel.getPcpSysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransDCR, transModel.getDcrSysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransICR, transModel.getIcrSysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransICR2, transModel.getIcr2SysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransPROD, transModel.getProdSysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransINCDNTDI, Long.valueOf(transModel.getIncdntDlIndctr()));
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransDCRCustomerGroup, transModel.getDcrCustGrpSysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransICRCustomerGroup, transModel.getIcrCustGrpSysSeq());
		DaaDealInfoDto.getDealMap().put(EnumSysField.TransICR2CustomerGroup, transModel.getIcr2CustGrpSysSeq());
		//DaaDealInfoDto.getDealMap().put(key, value);
		//DaaDealInfoDto.getDealMap().put(key, value);
		//DaaDealInfoDto.getDealMap().put(key, value);
				
		
	}
	
	
	

}
