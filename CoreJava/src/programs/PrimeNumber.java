package programs;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num = 43;
		boolean isPrime = true;

		if (num <= 0) {
			isPrime = false;
		} else
			for (int i = 2; i <= Math.sqrt(num); i++) {

				if (num % i == 0) {
					isPrime = false;
					break;
				}

			}

		System.out.println(num + " is prime: " + isPrime);
	}

}
