package com.forloopsprograms;

import java.util.Scanner;

public class HappyNumber {

	public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("enter a value");
      int n = sc.nextInt();
     
      int orignal=n;
      while(n!=0 && n!=4) {
    	n=getsumSquare(n);
      }
  
      if(n==1) {
    	  System.out.println("Happy number");
      }else {
    	  System.out.println("not a happy number");
      }
      
      
      
	}
	
	static int getsumSquare(int num) {
		int sum=0;
		
		
	    while(num>0) {
	    	int rem=num%10;
	    	 sum+=rem*rem;
	    	num=num/10;
	    	 
	    	  
	      }
		return sum;
	}

}
