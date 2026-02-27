package com.forloopsprograms;

import java.util.Scanner;

public class PrimeNumberWithAlphabetPrograms {

	public static void main(String[] args) {
		int n=0;
		int count = 0;
		//for (int i = 2; i < n; i++) {
			for (int j = 2; j <= 26; j++) {
				if (n % j == 0) {
					count++;
				}
				if (count == 2) {

					char ch = (char) ('A' + j );
					System.out.println(ch + "");

				}
			}
		//}
	}

}
