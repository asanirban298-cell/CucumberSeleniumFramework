package programs;

import java.util.Arrays;
import java.util.Stack;

public class SortAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 5, 24, 36, 4, 10, 6, 77, 89, 9, 10 };
		int temp;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] > arr[j]) {
					System.out.println(arr[i] + " > " + arr[j]);
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}
			}

		}

		System.out.println(Arrays.toString(arr));

	}

}
