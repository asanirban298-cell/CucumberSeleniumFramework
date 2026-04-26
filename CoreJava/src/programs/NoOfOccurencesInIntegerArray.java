package programs;

public class NoOfOccurencesInIntegerArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 4, 5, 5, 5, 4, 6, 6, 9, 4 };

		int[] freq = new int[256];

		for (int i : arr) {

			freq[i]++;

		}

		for (int i = 0; i < freq.length; i++) {

			if (freq[i] > 0) {

				System.out.print(i + ":" + freq[i]+" ");

			}

		}

	}

}
