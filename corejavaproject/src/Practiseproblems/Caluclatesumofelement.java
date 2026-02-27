package Practiseproblems;

public class Caluclatesumofelement {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];// why we not use the i why we use the arr[i] beacause the we want the values in
								// the array
								// we want the position of the arr not the indexes.
		}
		System.out.println(sum);
	}
}
