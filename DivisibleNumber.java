package com.codegnan.assignment3;

import java.util.Scanner;

public class DivisibleNumber {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the Number");
		int num = sc.nextInt();
		String result = (num % 5==0)? "Divisible by 5": 
			              "Not Divisible by 5";
			System.out.println("the number is :"+result);
		sc.close();

	}

}
