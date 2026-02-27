package com.OOPSprograms;

import java.util.Scanner;

public class Client {
	static Scanner sc=new Scanner(System.in);
	static  BankingApplication b=new  BankingApplication();
	static public void depoisit(double amount) {
		if(amount>0) {
			amount+=b.getBal();
			System.out.println("Amount after deposit:"+amount);
			
		}else {
			System.out.println("Invalid amount");
			
		}
	}
//deposite the amount:we can add the amount    
	public static void main(String[] args) {
		b.setAcno(12345678);
		b.setClientname("apple");
		b.setBal(5000);
		System.out.println(b.getAcno());
		System.out.println(b.getBal());
		System.out.println(b.getClientname());
		System.out.println("enter amount fpor deposit:");
		double a=sc.nextDouble();
		depoisit(a);
		
	}

}
