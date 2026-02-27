package com.forloopsprograms;

import java.util.Scanner;

public class PrimeNumberWithAlphabetsProgram {
	
	static boolean isPrime(int num) {
		if(num<2) {
			return false;
		}
		for (int i = 2; i <=num/2; i++) {
			if (num % i == 0) {
				return false;

			}
			
	}
		return true;
	}

	public static void main(String[] args) {
		
		for(int i=0;i<=26;i++) {
			if(isPrime(i)) {
				char ch=(char)('A'+i-1);
				System.out.print(ch+" ");
			}
			
		}
		
		
	}

}
