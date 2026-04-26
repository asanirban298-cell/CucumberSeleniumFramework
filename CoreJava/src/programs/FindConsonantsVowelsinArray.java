package programs;

import java.util.ArrayList;

public class FindConsonantsVowelsinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String word = "aeihgdjso";
		ArrayList<Character> vowels = new ArrayList<Character>();
		ArrayList<Character> consonants = new ArrayList<Character>();

		for (int i = 0; i < word.length(); i++) {

			if ('a' <= word.charAt(i) && word.charAt(i) <= 'z') {

				if (word.charAt(i) == 'a' || word.charAt(i) == 'e' || word.charAt(i) == 'i' || word.charAt(i) == 'o'
						|| word.charAt(i) == 'u') {

					vowels.add(word.charAt(i));

				} else {
					consonants.add(word.charAt(i));
				}

			}

		}
		System.out.println("The list of vowels is " + vowels);
		System.out.println("The count of vowels is " + vowels.size());

		System.out.println("The list of consonants is " + consonants);
		System.out.println("The count of consonants is " + consonants.size());

	}

}
