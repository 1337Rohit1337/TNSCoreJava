package com.tnsif.daytwo.loops;

public class WhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int i = 1;
        int factorial = 1;

        while (i <= 5) {
            factorial *= i;
            i++;
        }

        System.out.println("Factorial = " + factorial);
	}

}
