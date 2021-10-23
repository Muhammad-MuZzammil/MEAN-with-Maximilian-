package com.corrtec.corrrisk.common.enums;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.corrrisk.common.constants.ConstExposureType;
import com.corrtec.corrrisk.common.constants.ConstLimitHead;;

public enum EnumDealActionPerformed {
	
	Submitted(ConstLimitHead.Submitted),
	Blocked(ConstLimitHead.Blocked),
	Utilized(ConstLimitHead.Utilized),
	Mitigation(ConstLimitHead.Mitigation),
	None(ConstLimitHead.None),
	Cumulative(ConstLimitHead.Cumulative),
	Net(ConstLimitHead.Net),
	Gross(ConstLimitHead.Gross),
	UnAppDistEffects(ConstLimitHead.UnAppDistEffects),
	AppDistEffects(ConstLimitHead.AppDistEffects),
	UnAppDistEffectsAndExp(ConstLimitHead.UnAppDistEffectsAndExp),
	AppDistEffectsAndExp(ConstLimitHead.AppDistEffectsAndExp),
	DoActionOnLastStatus(ConstLimitHead.DoActionOnLastStatus);
	
	
	
	private final long dealActionPerformedOnCode;
	
	private EnumDealActionPerformed(long dealActionPerformedOnCode)
	{
		this.dealActionPerformedOnCode = dealActionPerformedOnCode;
	}
	
	public long getEnumLimitHead()
	{
		return this.dealActionPerformedOnCode;
	}
	
	public static EnumDealActionPerformed fromValue(long value) {
        for (EnumDealActionPerformed b : EnumDealActionPerformed.values()) {
            if (b.dealActionPerformedOnCode == value) {
                return b;
            }
        }
        return null;
    }


}
