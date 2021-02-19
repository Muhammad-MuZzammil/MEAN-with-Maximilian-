package com.corrtec.corrrisk.common.enums;
import com.corrtec.corrrisk.common.constants.ConstSysDealAction;
public enum EnumSysDealAction {
	
	BlockLimit(ConstSysDealAction.BlockLimit),
	UnBlockLimit(ConstSysDealAction.UnBlockLimit),
	BlockExposure(ConstSysDealAction.BlockExposure),
	UnBlockExposure(ConstSysDealAction.UnBlockExposure),
	UnBlockLastActionWF(ConstSysDealAction.UnBlockLastActionWF),
	BlockLastActionWF(ConstSysDealAction.BlockLastActionWF);
	
	private final long sysDealActionSysSeq;
	
	private EnumSysDealAction(long sysDealActionSysSeq) {
		this.sysDealActionSysSeq = sysDealActionSysSeq;
	}
	
	public long sysDealActionSysSeq() {
		return sysDealActionSysSeq;
	}
	
	public static EnumSysDealAction fromValue(long value) {
        for (EnumSysDealAction b : EnumSysDealAction.values()) {
            if (b.sysDealActionSysSeq == (value)) {
                return b;
            }
        }
        return null;
    }
}
