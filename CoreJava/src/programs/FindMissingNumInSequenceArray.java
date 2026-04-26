package programs;

public class FindMissingNumInSequenceArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 2, 3, 5, 6, 7 };

		for (int i = 1; i < arr.length + 1; i++) {

			boolean isFound = false;
			for (int j = 0; j < arr.length; j++) {

				if (arr[j] == i) {
					isFound = true;
					break;
				}

			}

			if (!isFound) {
				System.out.println(i);
			}

		}

	}

}
