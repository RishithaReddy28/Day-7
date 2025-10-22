package com.codegnan.fundamentals;

import java.util.Scanner;

public class DiscountCal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter amount");
		double amo=sc.nextDouble();
		double disc=(amo>=1000)?0.2:(amo<999 && amo>500)?0.1:0.0;
		double discamo=disc*amo;
		double remamo=amo-discamo;
		double perdisc=disc*100;
		System.out.println("after discount of "+perdisc+"% the amount is "+remamo);
		System.out.println("the discount amount is "+discamo);
		sc.close();
	}
}
