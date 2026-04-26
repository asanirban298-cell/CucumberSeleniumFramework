package programs;

public class ElementAtOddAndEvenIndicesArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

		// Even Index
		for (int i = 0; i < arr.length; i += 2) {

			System.out.println("Element at the " + i + "th index is " + arr[i]);

		}
		// Odd Index
		for (int i = 1; i < arr.length; i += 2) {

			System.out.println("Element at the " + i + "th index is " + arr[i]);

		}

	}

}
