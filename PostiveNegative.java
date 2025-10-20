package com.codegnan.assignment3;

import java.util.Scanner;

public class PostiveNegative {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the Number");
		int num = sc.nextInt();
		String result = (num > 0)? "Positive": 
			              
			(num < 0)? "Negative": "Zero";
		System.out.println("the number is :"+result);
		sc.close();

	}

}
