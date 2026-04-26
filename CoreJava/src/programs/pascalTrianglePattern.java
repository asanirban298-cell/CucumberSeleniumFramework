package programs;

public class pascalTrianglePattern {

	static int factorial(int n) {
		if (n == 0) {
			return 1;
		}
		return n * factorial(n - 1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;

		for (int i = 0; i <= n; i++) {
			for (int j = 0; j <= n - i; j++) {
				System.out.print(" ");
			}
			for (int j = 0; j <= i; j++) {
				System.out.print(" " + factorial(i) / (factorial(i - j) * factorial(j)));
			}
			System.out.println();
		}
	}

}
