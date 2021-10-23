package com.corrtec.core.configuration.businessPolicy.limittype;

import com.corrtec.core.configuration.businessPolicy.limittypeDisplay.LimittypeDisplayModel;

public class SysLimittypeLookupDto {

			private long sysSeq;
			
			private String lmtTypeCode;
			
			private String lmtTypeName;

			public SysLimittypeLookupDto(long sysSeq, String lmtTypeCode, String lmtTypeName) {
				super();
				this.sysSeq = sysSeq;
				this.lmtTypeCode = lmtTypeCode;
				this.lmtTypeName = lmtTypeName;
			}

			public long getSysSeq() {
				return sysSeq;
			}

			public void setSysSeq(long sysSeq) {
				this.sysSeq = sysSeq;
			}

			public String getLmtTypeCode() {
				return lmtTypeCode;
			}

			public void setLmtTypeCode(String lmtTypeCode) {
				this.lmtTypeCode = lmtTypeCode;
			}

			public String getLmtTypeName() {
				return lmtTypeName;
			}

			public void setLmtTypeName(String lmtTypeName) {
				this.lmtTypeName = lmtTypeName;
			}
			
			
			
			
	}
