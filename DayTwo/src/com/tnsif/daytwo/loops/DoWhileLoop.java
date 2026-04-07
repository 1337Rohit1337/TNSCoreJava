package com.tnsif.daytwo.loops;

public class DoWhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int num = 153;
        int temp = num;
        int sum = 0;

        do {
            int digit = temp % 10;
            sum += digit * digit * digit;
            temp /= 10;
        } while (temp != 0);

        if (sum == num) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
	}

}
