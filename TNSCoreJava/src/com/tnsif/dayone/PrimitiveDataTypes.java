package com.tnsif.dayone;

public class PrimitiveDataTypes {
	public static void main(String args[]) {
		
		
		byte byte1= 127;
		byte byte2= -128;	
		System.out.println("Range of byte is "+ byte1
				+ " to "+byte2 );
		
		
		short shortMax= 32767;
		short shortMin= -32768	;	
		System.out.println(shortMax+" "+shortMin);
		
		int minInt= -2147483648;
		int maxInt=	2147483647;	
		System.out.println(minInt+ " " +maxInt);
		
		
		long maxLong=9223372036854775807L;
		long minlong=-9223372036854775808L;		
		System.out.println(maxLong+ " "+ minlong);
	}
}
