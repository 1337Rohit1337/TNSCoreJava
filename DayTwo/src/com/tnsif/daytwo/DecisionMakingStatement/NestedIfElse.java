package com.tnsif.daytwo.DecisionMakingStatement;

public class NestedIfElse {
	public static void main(String args[]) {
		int a=1;
		int b=2;
		int c=3;
		if(a>b) {
			if(a>c) {
				System.out.println("A is greatest");
			}else {
				System.out.println("C is greatest");
			}
		}
		if(c>b) {
				System.out.println("C is greatest");
			}
		}
		
	
}
