package com.arraysprograms;

public class Reverseanumber {

	public static void main(String[] args) {
		int[] num = { 12, 305, 44, 9 };
		
		
		for (int i = 0; i < num.length; i++) {
			int n=num[i];
			//int rem = 0;
			int rev=0;
			while (n > 0) {
				int rem = n% 10;
				rev=rev*10+rem;
				n = n / 10;
			}
			System.out.println(rev);
		}
		
	

	}
}
