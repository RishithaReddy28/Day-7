package com.codegnan.fundamentals;

import java.util.Scanner;

public class Taxbracket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Salary: ");
		double sal=sc.nextDouble();
		double taxRate=(sal<300000)?(0.05)
				:(sal>300000 && sal<1000000)?(0.10)
						:(0.15);
		double tax=sal*taxRate;
		tax+=(sal>2000000)?(tax*0.01):0;
		System.out.println(tax);
		sc.close();
	}
}
