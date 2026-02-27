package Practiseproblems;

import java.util.Scanner;

public class Armstrongnumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
		int rem = 0;
		int sum = 0;
		int power = 0;
		while (n != 0) {
			rem = n % 10;
			sum = sum + rem;
			power = power * rem;
			n = n / 10;
		}
		if (sum == n) {
			System.out.println("armstrong number");
		} else {
			System.out.println("not a armstrong number");
		}
	}

}
