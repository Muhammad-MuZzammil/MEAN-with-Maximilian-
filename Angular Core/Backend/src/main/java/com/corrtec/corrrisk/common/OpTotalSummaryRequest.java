package com.corrtec.corrrisk.common;

import java.io.Serializable;

@SuppressWarnings("serial")
public class OpTotalSummaryRequest implements Serializable {

	String selector;
	String summaryType;

	public String getSelector() {
		return selector;
	}

	public void setSelector(String selector) {
		this.selector = selector;
	}

	public String getSummaryType() {
		return summaryType;
	}

	public void setSummaryType(String summaryType) {
		this.summaryType = summaryType;
	}

	@Override
	public String toString() {
		return "OpTotalSummaryRequest [selector=" + selector + ", summaryType=" + summaryType + "]";
	}

}