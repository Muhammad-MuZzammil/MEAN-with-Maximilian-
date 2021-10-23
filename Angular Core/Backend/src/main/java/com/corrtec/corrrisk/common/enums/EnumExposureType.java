package com.corrtec.corrrisk.common.enums;

import com.corrtec.corrrisk.common.constants.ConstExposureType;

public enum EnumExposureType {
	
	Cumulative(ConstExposureType.Cumulative),
	Net(ConstExposureType.Net),
	Gross(ConstExposureType.Gross),
	UnAppDistEffects(ConstExposureType.UnAppDistEffects),
	AppDistEffects(ConstExposureType.AppDistEffects);
	
	
	private final long exposureType;
	
	private EnumExposureType(long exposureType) {
		this.exposureType = exposureType;
	}
	
	public long exposureType() {
		return exposureType;
	}
	
	public static EnumExposureType fromValue(long value) {
        for (EnumExposureType b : EnumExposureType.values()) {
            if (b.exposureType == (value)) {
                return b;
            }
        }
        return null;
    }
	

}
