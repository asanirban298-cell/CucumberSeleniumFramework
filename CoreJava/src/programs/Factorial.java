package programs;

public class Factorial {

	public static int factorialRec(int n) {

		if (n == 0 || n == 1) {
			return 1;
		} else
			return n * factorialRec(n - 1);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Iterative approach
		int n = 5;
		int product = 1;

		for (int i = 0; i <= n; i++) {

			if (i == 0 || i == 1) {
				continue;
			}
			else
				product *= i;
			

		}

		System.out.println("Th factorial of " + n + " is " + product);

		// Recursive approach
		System.out.println("Th factorial of " + n + " is " + factorialRec(n));

	}

}
