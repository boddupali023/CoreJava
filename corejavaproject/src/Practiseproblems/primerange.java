package Practiseproblems;

public class primerange {

	public static void main(String[] args) {

		// For each number i from 1 to 100:
		// Count how many numbers divide i
		// If the count is exactly 2, print i.
		// This prints all prime numbers in the range 1 to 100.

		for (int i = 1; i <= 100; i++) { // i is asuume like primecode n

			int count = 0; // count = 0
			for (int j = 1; j <= i; j++) { // j is asume like primecode i
				if (i % j == 0) {
					count++;                                          //Example trace for i = 5:
				}                                                    // Inner loop checks j = 1, 2, 3, 4, 5:
			}                                                          // 5 % 1 = 0 → count = 1
				                                                       // 5 % 2 = 1 → not divisible
				                                                      // 5 % 3 = 2 → not divisible
				                                                      // 5 % 4 = 1 → not divisible
				                                                      // 5 % 5 = 0 → coun=2
			if (count == 2) {
				System.out.println(i);
			}
		}
	}
}
