package com.codegnan.javafundmentals;

import java.util.Scanner;

public class Reverseofnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int num=sc.nextInt();
		int originalnumber=num;
		int reversedNumber=0;
		
		while(num!=0) {
			int reminder=num%10;
			reversedNumber=reversedNumber*10+reminder;
			num/=10;
		}
		
		if(reversedNumber>0)
		{
	
		System.out.println("reversed numner is "+reversedNumber);
		}
		else {
			System.out.println("reversed numner is "+reversedNumber*-1);
		}
		
	}

}
