package com.corrtec.corrrisk.daa.common;

public class DAABasePF<T extends DAADealActorModel, U extends DAADealActorDetailModel, V extends DAADealActorExposureModel, X extends DAADealActorModel, Y extends DAADealActorDetailModel, Z extends DAADealActorExposureModel, PF1 extends DAADealActorModel, PF2 extends DAADealActorDetailModel, PF3 extends DAADealActorExposureModel>
		extends DAABase<T, U, V, X, Y, Z> {

	private DAADealActor<PF1, PF2, PF3> daaDealPf;

	public DAABasePF() {

	}

	public DAABasePF(DAADealActor<T, U, V> daaDealCust, DAADealActor<X, Y, Z> daaDealCtry,
			DAADealActor<PF1, PF2, PF3> daaDealPf) {
		super(daaDealCust, daaDealCtry);
		this.daaDealPf = daaDealPf;
	}

	@Override
	public void createDAA(DAADealInfoDto daaDealInfoDto) {
		super.createDAA(daaDealInfoDto);
		this.daaDealPf.generateAndSaveAllRows(daaDealInfoDto);
		this.daaDealPf.updateIsLimitChange(daaDealInfoDto);
	}

	@Override
	public void deleteDAA(DAADealInfoDto daaDealInfoDto) {
		super.deleteDAA(daaDealInfoDto);
		this.daaDealPf.deleteAllRows(daaDealInfoDto);
	}
}
