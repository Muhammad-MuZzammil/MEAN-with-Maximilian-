package com.corrtec.core.setup.counterpartytier;

public class CounterPartyTierCounterPartyDto {

	private long sysSeq;
	private String cbcode;
	private String cbname;
//	private Long cbtierSysSeq;
	
	public CounterPartyTierCounterPartyDto()
	{
		
	}
	
	public CounterPartyTierCounterPartyDto(long sysSeq, String cbcode, String cbname) {
		super();
		this.sysSeq = sysSeq;
		this.cbcode = cbcode;
		this.cbname = cbname;
	}
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getCbcode() {
		return cbcode;
	}
	public void setCbcode(String cbcode) {
		this.cbcode = cbcode;
	}
	public String getCbname() {
		return cbname;
	}
	public void setCbname(String cbname) {
		this.cbname = cbname;
	}
	

}
