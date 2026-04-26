package programs;

import java.util.Arrays;

public class MergeTwoSortedArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arrA = { 4, 10, 44, 45, 54, 70 };
		int[] arrB = { 44, 60, 86, 100, 110 };
		int mergedArr[] = new int[arrA.length + arrB.length];

		int i = 0;
		int j = 0;

		int k = 0;
		while (i < arrA.length && j < arrB.length) {

			if (arrA[i] <= arrB[j]) {
				mergedArr[k++] = arrA[i++];
			} else
				mergedArr[k++] = arrB[j++];

		}

		
		while (i < arrA.length) {
			mergedArr[k++] = arrA[i++];
		}

		while (j < arrB.length) {
			mergedArr[k++] = arrB[j++];
		}

		System.out.println(Arrays.toString(mergedArr));

	}

}
