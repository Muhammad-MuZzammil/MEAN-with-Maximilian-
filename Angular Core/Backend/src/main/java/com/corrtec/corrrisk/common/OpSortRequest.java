package com.corrtec.corrrisk.common;

import java.io.Serializable;

@SuppressWarnings("serial")
public class OpSortRequest implements Serializable {

	String selector;
	boolean desc;

	public String getSelector() {
		return selector;
	}

	public void setSelector(String selector) {
		this.selector = selector;
	}

	public boolean isDesc() {
		return desc;
	}

	public void setDesc(boolean desc) {
		this.desc = desc;
	}

	@Override
	public String toString() {
		return "OpSortRequest [selector=" + selector + ", desc=" + desc + "]";
	}

}
