package programs;

import java.util.Arrays;
import java.util.Stack;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		int reverse[] = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {

			reverse[i] = arr[arr.length - 1 - i];

		}

		System.out.println(Arrays.toString(reverse));

		// Using Stack

		Stack<Integer> stack = new Stack<>();
		int[] revArr = new int[arr.length];

		for (Integer n : arr) {

			stack.push(n);

		}

		for (int i = 0; i < revArr.length; i++) {

			revArr[i] = stack.pop();

		}

		System.out.println(Arrays.toString(revArr));

	}

}
