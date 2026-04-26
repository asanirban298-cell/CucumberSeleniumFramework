package programs;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Using a third variable
		int a = 60;
		int b = 54;
		/*
		 * int temp;
		 * 
		 * temp = a; a = b; b = temp;
		 * 
		 * System.out.println("a: " + a); System.out.println("b: " + b);
		 */

		// Using no third variable

		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println("a: " + a);
		System.out.println("b: " + b);

	}

}
