package programs;

public class SecondLargestElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 25, 6555, 786, 3, 6, 75 };
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i] > largest) {

				secondLargest = largest;
				largest = arr[i];

			} else if (secondLargest <= arr[i] && arr[i] <= largest) {

				secondLargest = arr[i];

			}

		}
		System.out.println(secondLargest);

	}

}
