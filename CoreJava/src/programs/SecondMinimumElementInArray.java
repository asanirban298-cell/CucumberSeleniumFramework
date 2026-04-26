package programs;

public class SecondMinimumElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 25, 6555, 786, 3, 6, 75 };
		int min = Integer.MAX_VALUE;
		int secondMin = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i] < min) {

				secondMin = min;
				min = arr[i];

			} else if (secondMin >= arr[i] && arr[i] >= min) {

				secondMin = arr[i];

			}

		}
		System.out.println(secondMin);
		
	}

}
