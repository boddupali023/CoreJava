package com.arraysprograms;

public class reverseofString {

	public static void main(String[] args) {
		int[] arr = { 1010, 1000, 0200, 0210 };
		
		for (int i = 0; i < arr.length; i++) {// 0
			String str ="";
			String str1=str+arr[i];
			String s="";
			for(int j=str1.length()-1;j>=0;j--) {
				s+=str1.charAt(j);
				
			}
			System.out.println(s);
		}
		
		
	}

}
