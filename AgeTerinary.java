package com.codegnan.fundamentals;

import java.util.Scanner;

public class AgeTerinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age");
		int num=sc.nextInt();
		String result=(num<12)?"Child"
				:(num>=12 && num<=19)?"Teenager"
						:(num>=20 && num<=64)?"Adult"
								:"Senoir";
		System.out.println(result);
		sc.close();
	}
}
