package programs;

public class VPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 6;

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= i; j++) {

				if (j == i) {

					System.out.print("*");
				} else {
					System.out.print(" ");
				}

			}

			for (int j = 1; j <= 2 * (n - i); j++) {

				System.out.print(" ");

			}

			System.out.print("*");

			System.out.println();

		}

	}

}
