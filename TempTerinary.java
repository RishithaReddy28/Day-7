package com.codegnan.fundamentals;

import java.util.Scanner;

public class TempTerinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Temperature in celcuis: ");
		int temp=sc.nextInt();
		String result=(temp>=30)?"Hot":(temp>15 && temp<30)?"Moderate":"Cold";
		System.out.println(result);
		sc.close();
	}
}
