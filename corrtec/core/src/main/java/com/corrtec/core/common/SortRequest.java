package com.corrtec.core.common;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SortRequest  implements Serializable{
	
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
		return "SortRequest [selector=" + selector + ", desc=" + desc + "]";
	}
	
	
	
}
