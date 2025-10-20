package com.codegnan.assignment3;
import java .util.Scanner;
public class LeapYear {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the year :");
		
		int Year = sc.nextInt();
		if ((Year % 4 == 0 && Year % 100 != 0)||(Year % 400 == 0)) {
			System.out.println(Year + "is a LeapYear");
			
		} else {
			System.out.println(Year + " is not a LeapYear");
		}
		sc.close();
	}

}
