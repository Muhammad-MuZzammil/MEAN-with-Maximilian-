package com.corrtec.corrrisk.common.dealdualoprrule;

/**
 * @author Natesh Kumar
 *
 */
public class DealDualOprRuleDTO {

	private Integer isDual;
	private Integer isDualOprBySameUser;
	
	

	public DealDualOprRuleDTO(Integer isDual, Integer isDualOprBySameUser) {
		super();
		this.isDual = isDual;
		this.isDualOprBySameUser = isDualOprBySameUser;
	}

	public Integer getIsDual() {
		return isDual;
	}

	public void setIsDual(Integer isDual) {
		this.isDual = isDual;
	}

	public Integer getIsDualOprBySameUser() {
		return isDualOprBySameUser;
	}

	public void setIsDualOprBySameUser(Integer isDualOprBySameUser) {
		this.isDualOprBySameUser = isDualOprBySameUser;
	}
	
	
	
	
	
}
