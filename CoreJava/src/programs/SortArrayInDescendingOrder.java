package programs;

import java.util.Arrays;

public class SortArrayInDescendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 5, 24, 36, 4, 10, 6, 77, 89, 9, 10 };
		int temp;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] > arr[i]) {

					temp = arr[j];
					arr[j] = arr[i];
					arr[i] = temp;

				}
			}

		}

		System.out.println(Arrays.toString(arr));

	}

}
