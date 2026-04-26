package programs;

public class CheckIfArraySorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 5, 24, 36, 4, 10, 6, 77, 89, 9, 10 };
		boolean isSorted = true;

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i] > arr[i + 1]) {

				isSorted = false;
				break;

			}

		}

		System.out.println(isSorted);

	}

}
