package com.corrtec.core.configuration.businessPolicy.limittype;

import com.corrtec.core.configuration.businessPolicy.limittypeDisplay.LimittypeDisplayModel;

public class SysLimittypeGridDto {

			private long sysSeq;
			
			private String lmtTypeCode;
			
			private String lmtTypeName;
			
			private Integer isDisplayInGrid;
			
			private Byte isGrossLmt;
			
			private Integer sortOrder;
				
			
			public Integer getSortOrder() {
				return sortOrder;
			}


			public void setSortOrder(Integer sortOrder) {
				this.sortOrder = sortOrder;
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


			public Integer getIsDisplayInGrid() {
				return isDisplayInGrid;
			}


			public void setIsDisplayInGrid(Integer isDisplayInGrid) {
				this.isDisplayInGrid = isDisplayInGrid;
			}


			public Byte getIsGrossLmt() {
				return isGrossLmt;
			}


			public void setIsGrossLmt(Byte isGrossLmt) {
				this.isGrossLmt = isGrossLmt;
			}

			
	}
