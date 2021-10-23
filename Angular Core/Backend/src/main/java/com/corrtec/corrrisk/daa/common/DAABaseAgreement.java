package com.corrtec.corrrisk.daa.common;

public class DAABaseAgreement<T extends DAADealActorModel, U extends DAADealActorDetailModel, V extends DAADealActorExposureModel, X extends DAADealActorModel, Y extends DAADealActorDetailModel, Z extends DAADealActorExposureModel, AGR1 extends DAADealActorModel, AGR2 extends DAADealActorDetailModel, AGR3 extends DAADealActorExposureModel>
		extends DAABase<T, U, V, X, Y, Z> {

	private DAADealActor<AGR1, AGR2, AGR3> daaDealAgreement;

	public DAABaseAgreement() {

	}

	public DAABaseAgreement(DAADealActor<T, U, V> daaDealCust, DAADealActor<X, Y, Z> daaDealCtry,
			DAADealActor<AGR1, AGR2, AGR3> daaDealAgreement) {
		super(daaDealCust, daaDealCtry);
		this.daaDealAgreement = daaDealAgreement;
	}

	@Override
	public void createDAA(DAADealInfoDto daaDealInfoDto) {
		super.createDAA(daaDealInfoDto);
		if (daaDealInfoDto.isContingentDist()) {
			this.daaDealAgreement.generateAndSaveAllRows(daaDealInfoDto);
		}
	}

	@Override
	public void deleteDAA(DAADealInfoDto daaDealInfoDto) {
		super.deleteDAA(daaDealInfoDto);
		if (daaDealInfoDto.isContingentDist()) {
			this.daaDealAgreement.deleteAllRows(daaDealInfoDto);
		}
	}
}
