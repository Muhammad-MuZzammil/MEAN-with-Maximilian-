package com.corrtec.corrrisk.violations.common.dtos;

public class RestrictionsDetailDto {

	private String generalRestrictions;
	private String exceptionalRestrictions;
	private String actorName;

	public RestrictionsDetailDto() {
		super();

	}

	public RestrictionsDetailDto(String generalRestrictions, String exceptionalRestrictions, String actorName) {
		super();
		this.generalRestrictions = generalRestrictions;
		this.exceptionalRestrictions = exceptionalRestrictions;
		this.actorName = actorName;
	}

	public String getGeneralRestrictions() {
		return generalRestrictions;
	}

	public void setGeneralRestrictions(String generalRestrictions) {
		this.generalRestrictions = generalRestrictions;
	}

	public String getExceptionalRestrictions() {
		return exceptionalRestrictions;
	}

	public void setExceptionalRestrictions(String exceptionalRestrictions) {
		this.exceptionalRestrictions = exceptionalRestrictions;
	}

	public String getActorName() {
		return actorName;
	}

	public void setActorName(String actorName) {
		this.actorName = actorName;
	}

}
