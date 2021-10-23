package com.corrtec.corrrisk.daa.common;

import java.util.List;

/**
 * @author Syed Ghulam Dastagir
 */

public class DAACompleteRows<T extends DAADealActorModel, U extends DAADealActorDetailModel, V extends DAADealActorExposureModel> {
	public List<T> listDealActors;
	public List<U> listDealActorsDetail;
	public List<V> listDealActorsExposure;
}
