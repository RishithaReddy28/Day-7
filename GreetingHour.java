package com.codegnan.fundamentals;

import java.util.Scanner;

public class GreetingHour {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Time ");
		int time=sc.nextInt();
		System.out.println("Enter AM or PM");
		String ampm=sc.next().toUpperCase();
		String Greet=(time>=5 && time<12 && ampm.equals("AM"))?"Good Morning":
			(time>=12 && time<5 && ampm.equals("PM"))?"Good Afternoon":
				(time>=5 && time<10 && ampm.equals("PM"))?"Good Evening":"Good Night";
		System.out.println(Greet);
		sc.close();

	}

}
