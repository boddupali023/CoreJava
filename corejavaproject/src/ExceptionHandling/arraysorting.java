package ExceptionHandling;

public class arraysorting {

	public static void main(String[] args) {
		int[][] arr = { { 1, 1, 0 }, { 1, 1, 1 }, { 0, 1, 1 } };
		boolean row[] = new boolean[arr.length];
		boolean col[] = new boolean[arr[0].length];// Column length
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				if (arr[i][j] == 0) {
					row[i] = true;
					col[j] = false;
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if (row[i] || col[j]) {
					arr[i][j] = 0;
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.println(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
}
