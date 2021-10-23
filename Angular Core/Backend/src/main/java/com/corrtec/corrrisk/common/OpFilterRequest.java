package com.corrtec.corrrisk.common;

import java.io.Serializable;

@SuppressWarnings("serial")
public class OpFilterRequest implements Serializable {
	String field;
	String operator;
	String value;
	String logicalOperator;

	public String getField() {
		return field;
	}

	public void setField(String field) {
		this.field = field;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getLogicalOperator() {
		return logicalOperator;
	}

	public void setLogicalOperator(String logicalOperator) {
		this.logicalOperator = logicalOperator;
	}

	@Override
	public String toString() {
		return "OpFilterRequest [field=" + field + ", operator=" + operator + ", value=" + value + ", logicalOperator="
				+ logicalOperator + "]";
	}

}
