package Practiseproblems;

import java.util.Scanner;

public class primenumbers {

	public static void main(String[] args) {
		// prime numbers a number is divisiable by 1 and itsels: 2,3,5,7,11,13,
		// for example: 3
		// the 3 is divisible by 1 and itself means 3
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
		int count = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++; // Divisors of 7 = {1, 7}There are exactly 2 numbers because the count must be 2 that divide 7 without remainder
							
			}
		}
		if (count == 2) { // count == 2
							// i = 1 → 7 % 1 = 0 → count becomes 1 ✅
							// i = 2 → 7 % 2 = 1 → count stays 1 ❌
							// i = 3 → 7 % 3 = 1 → count stays 1 ❌
							// i = 4 → 7 % 4 = 3 → count stays 1
							// i = 5 → 7 % 5 = 2 → count stays 1 ❌
							// i = 6 → 7 % 6 = 1 → count stays 1 ❌
							// i = 7 → 7 % 7 = 0 → count becomes 2 ✅
			// So count = number of divisors of 7 =2
			System.out.println("prime number");
		} else {
			System.out.println("not a prime");
		}

	}
}
