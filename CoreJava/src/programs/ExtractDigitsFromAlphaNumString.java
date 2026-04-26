package programs;

public class ExtractDigitsFromAlphaNumString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "a3dkw4ebdj87sds23f42";

		StringBuilder strB = new StringBuilder();

		for (char c : str.toCharArray()) {

			if (Character.isDigit(c)) {

				strB.append(c);

			}

		}
		System.out.println(strB);

	}

}
