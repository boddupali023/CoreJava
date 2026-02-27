package com.arraysprograms;

import java.util.Arrays;

public class appendoftwoarrays {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		int[] num = { 6, 7, 8, 9, 10 };
		int length = arr.length + num.length;
		int[] full = new int[length];
		int index = 0;
		for (int i = 0; i < arr.length; i++) {
			// total length=arr[i]
			full[index] = arr[i];
			index++;
		}
		for (int i = 0; i < num.length; i++) {
			full[index] = num[i];
			index++;
		}
		System.out.println(Arrays.toString(full));
	}
}

//another way
//		//for (int i = 0; i < arr.length; i++) {
//			full[i] = arr[i];
//		}
//		for (int j = 0; j < full.length; j++) {
//			full[arr.length[j]] = num[j];
//		}
//	}
//}
