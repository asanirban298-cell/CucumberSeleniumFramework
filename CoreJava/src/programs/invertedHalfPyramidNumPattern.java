package programs;

public class invertedHalfPyramidNumPattern {

	public static void main(String args[]) {
		int n = 5;

		for (int i = n; i >= 1; i--) {

			for (int j = 1; j <= i; j++) {

				System.out.print(j);

			}

			System.out.println();

		}
		System.out.println();

		// Another pattern of similar type

		int num = 1;
		for (int i = n; i >= 1; i--) {

			if (i == 2 || i % 2 != 0) {

				for (int j = 1; j <= i; j++) {
					System.out.print(num);
				}
				num++;
			} else
				continue;
			System.out.println();
		}

		

	}

}
