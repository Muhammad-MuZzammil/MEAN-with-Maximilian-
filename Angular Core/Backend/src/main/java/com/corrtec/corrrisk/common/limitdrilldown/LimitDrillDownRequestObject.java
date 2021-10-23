/**
 * 
 */
package com.corrtec.corrrisk.common.limitdrilldown;

/**
 * This is a class which contains the request parameters while fetching limits
 * drilldown for various type of limits. <br><br>
 * <b> Attribute actorType : Possible values are: </b> <br>
 * Country Limits = 1010 <br>
 * Customer Limits = 1020 <br>
 * Contingent Limits = 1030 <br>
 * Portfolio Limit = 1040 <br>
 * <br>
 * <b> Attribute drillDownType: Possible values are: </b> <br>
 * Submitted = 10 <br>
 * Utilized = 20 <br>
 * Mitigated = 30 <br>
 * Blocked = 40 <br>
 * Available Reserved = 50 <br>
 * 
 * @author asadsheikh
 *
 */
public class LimitDrillDownRequestObject {

	private long actorType;

	private long limitDetailSysSeq;

	private int drillDownType;

	public LimitDrillDownRequestObject(long actorType, long limitDetailSysSeq, int drillDownType) {
		super();
		this.actorType = actorType;
		this.limitDetailSysSeq = limitDetailSysSeq;
		this.drillDownType = drillDownType;
	}

	public long getActorType() {
		return actorType;
	}

	public void setActorType(long actorType) {
		this.actorType = actorType;
	}

	public long getLimitDetailSysSeq() {
		return limitDetailSysSeq;
	}

	public void setLimitDetailSysSeq(long limitDetailSysSeq) {
		this.limitDetailSysSeq = limitDetailSysSeq;
	}

	public int getDrillDownType() {
		return drillDownType;
	}

	public void setDrillDownType(int drillDownType) {
		this.drillDownType = drillDownType;
	}

}
