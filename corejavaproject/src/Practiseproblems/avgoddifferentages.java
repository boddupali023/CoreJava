package Practiseproblems;

public class avgoddifferentages {

	public static void main(String[] args) {
		// avg of different ages avg=sum of observations
		// -------------------
		// num of observations

		int[] arr = { 20, 22, 18, 35, 48, 26, 87, 70 };
		int sum = 0;
		int avg = 0;
		int num = arr.length;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		avg = sum / num;
		System.out.println(avg);
	}

}
