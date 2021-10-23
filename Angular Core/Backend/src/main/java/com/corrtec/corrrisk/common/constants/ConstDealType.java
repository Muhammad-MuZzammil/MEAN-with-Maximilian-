package com.corrtec.corrrisk.common.constants;

public final class ConstDealType {
	public static final int T = 1; 
	public static final int TA = 2;
	public static final int PB = 3;
	public static final int PBA = 4;
	public static final int D = 5;
	public static final int DA = 6;
	public static final int G = 9;
	public static final int C = 8;
	public static final int MS = 13;
	public static final int EACOUNTRY =1010;
	public static final int EACUSTOMER = 1020;
	public static final int EAMENUSYSSEQCUSTOMER = 131889;
	public static final int EAMENUSYSSEQCOUNTRY = 131888;
	
	
	public static final int EAPBMENUSYSSEQCUSTOMER = 137683;
	public static final int EAPBMENUSYSSEQCOUNTRY = 137637;
	public static final int	 PDTMENUSYSSEQ=108030;
	public static final int	 PDPBMENUSYSSEQ=108346;
	
	public static final int PP = 12;
	 
	 
	public static int getDealTypeIntConst(String dealType)
	{
		
		switch(dealType) {
		
			case "T":
			case "t":
				return (int)1;
			
			case "pb":
			case "Pb":
			case "pB":
			case "PB":
				return (int)3;
			
			case "pba":
			case "Pba":
			case "pBa":
			case "PBa":
			case "pbA":
			case "PbA":
			case "pBA":
			case "PBA":
				return (int)4;
				
			default :
				return -1;
		}
		
	}
	
	
	public static long getDealTypeLongConst(String dealType)
	{
		
		switch(dealType) {
		
			case "T":
			case "t":
				return (long)1;
			
			case "pb":
			case "Pb":
			case "pB":
			case "PB":
				return (long)3;
			
			default :
				return -1;
		}
		
	}
	
	
	
}
