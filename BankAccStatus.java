package com.codegnan.fundamentals;

import java.util.Scanner;

public class BankAccStatus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Amount");
		double amo=sc.nextDouble();
		String result=(amo>=1000)?("Good Standing")
				:(amo<=999 && amo>500)?("low balence")
						:("Account Overdrawn");
		System.out.println("the status is "+result);
		sc.close();
	}

}
