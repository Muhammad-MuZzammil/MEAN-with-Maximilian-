package com.corrtec.corrrisk.daa.common;

import org.springframework.stereotype.Component;

/**
 * @author Syed Ghulam Dastagir
 */

@Component
public class DAABase<T extends DAADealActorModel, U extends DAADealActorDetailModel, V extends DAADealActorExposureModel, X extends DAADealActorModel, Y extends DAADealActorDetailModel, Z extends DAADealActorExposureModel> {

	private DAADealActor<T, U, V> daaDealCust;
	private DAADealActor<X, Y, Z> daaDealCtry;

	public DAABase() {

	}

	public DAABase(DAADealActor<T, U, V> daaDealCust, DAADealActor<X, Y, Z> daaDealCtry) {
		this.daaDealCust = daaDealCust;
		this.daaDealCtry = daaDealCtry;
	}

	public void createDAA(DAADealInfoDto daaDealInfoDto) {
		// CREATE ROW IN DAATRANSCUST , DTL , EXP & SAVE TO DATABASE
		this.daaDealCust.generateAndSaveAllRows(daaDealInfoDto);
		daaDealCust.updateIsLimitChange(daaDealInfoDto);
		// CREATE ROW IN DAATRANSCTRY , DTL , EXP & SAVE TO DATABASE
		this.daaDealCtry.generateAndSaveAllRows(daaDealInfoDto);
		daaDealCtry.updateIsLimitChange(daaDealInfoDto);
	}

	public void deleteDAA(DAADealInfoDto daaDealInfoDto) {
		this.daaDealCust.deleteAllRows(daaDealInfoDto);
		this.daaDealCtry.deleteAllRows(daaDealInfoDto);
	}

}
