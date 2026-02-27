package com.forloopsprograms;

import java.util.Random;
import java.util.Scanner;

public class ConsoleBasedApplication {

	public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    //System.out.println("enter a value");
  
     Random ad = new Random();
     int a =ad.nextInt(10)+1;
     int n;
     int attemptnumber=0;
     int maxattamts=3;
     while(attemptnumber<maxattamts) {
    	 n=sc.nextInt();
    	 attemptnumber++;
    	 if(n==a) {
    		 System.out.println("you won guess number");
    		}else if(n>a){
    			System.out.println("it is high");
    			
    		}else {
    			System.out.println("it is low");
    		}
    	
     }
     if(attemptnumber==maxattamts) {
    	 System.out.println("your attamts are over");
    	 System.out.println("the correct  number is:"+a);
     }
	}

}
