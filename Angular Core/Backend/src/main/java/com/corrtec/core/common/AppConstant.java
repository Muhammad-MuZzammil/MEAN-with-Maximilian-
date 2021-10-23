package com.corrtec.core.common;

import java.util.Arrays;
import java.util.List;

public class AppConstant {


static	final List<Integer> LookUpStatuses = Arrays.asList(10,0);
static	final List<Long> LookUpLStatuses = Arrays.asList(10L,0L);
static	final List<Long> statusToShowAtLookup = Arrays.asList(20L,30L);

public static List<Integer> getLookupstatuses() {
	return LookUpStatuses;
}

public static List<Long> getLookupLstatuses() {
	return LookUpLStatuses;
}
public static List<Long> getStatustoshowatlookup() {
	return statusToShowAtLookup;
}
	
}
