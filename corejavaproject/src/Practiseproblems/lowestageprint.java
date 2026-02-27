package Practiseproblems;

public class lowestageprint {

	public static void main(String[] args) {
		int[] age = { 60,20, 40, 80, 50, 30 };
		int min = age[0];
		for (int i = 0; i < age.length; i++) {
			if (age[i] < min) {
				min = age[i];// 20

				System.out.println(min);
			}

		}
	}

}

