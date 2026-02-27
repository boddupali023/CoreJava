package com.arraysprograms;

public class addtwoNumbersSameastargetvalue {

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		int targetnumber = 10;
		for (int i = 0; i < num.length; i++) {
			for (int j = i + 1; j < num.length; j++) {
				if (num[i]+num[j] == targetnumber) {

				}
				System.out.println(num[i]+"+"+num[j]+"="+targetnumber);
			}
		}
	}
}
