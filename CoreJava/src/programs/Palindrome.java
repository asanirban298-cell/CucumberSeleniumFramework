package programs;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Anirban";
		String nameLC = name.toLowerCase();
		String reverse = "";
		boolean isPalindrome = false;

		for (int i = nameLC.length() - 1; i >= 0; i--) {

			reverse += nameLC.charAt(i);
		}
		if (reverse.equals(nameLC)) {
			isPalindrome = true;
		}

		System.out.println("The string is Palindrome: " + isPalindrome);

	}

}
