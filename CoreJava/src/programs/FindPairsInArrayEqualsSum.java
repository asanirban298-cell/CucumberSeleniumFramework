package programs;

import java.util.Arrays;
import java.util.HashSet;

public class FindPairsInArrayEqualsSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Naive - This approach will work for unsorted/sorted

		int[] arr = { 1, 22, 7, 3, 6, 0 };
		int sum = 13;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == sum) {

					System.out.println("The elements whose sum is " + sum + " are " + arr[i] + " and " + arr[j]);

				}

			}

		}

		// Using sorting and 2 pointer technique

		int left = 0;
		int right = arr.length - 1;

		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));

		while (left < right) {

			int target = arr[left] + arr[right];

			if (target == sum) {
				System.out.println("The elements whose sum is " + sum + " are " + arr[left] + " and " + arr[right]);
				break;

			} else if (target < sum) {

				left++;

			} else
				right--;

		}

		// Using HashSet - This approach will work for unsorted/sorted

		HashSet<Integer> set = new HashSet<>();

		for (int i = 0; i < arr.length; i++) {

			int complement = sum - arr[i];

			if (set.contains(complement)) {
				System.out.println("The elements whose sum is " + sum + " are " + arr[i] + " and " + complement);
			}
			set.add(arr[i]);

		}

	}

}
