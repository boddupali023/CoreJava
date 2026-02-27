package com.patternsprograms;

public class LeftTriangle {
	int i, j;

	public static void main(String[] args) {

		for (int i = 1; i <= 6; i++) {
			for (int j = i; j <= i; j++) {
				System.out.print(" * ");
			}
			System.out.println();
		}

	}
}