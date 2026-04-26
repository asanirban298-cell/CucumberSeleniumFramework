package programs;

import java.util.HashMap;

public class AnagramString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1 = "madam";
		String str2 = "listen";
		boolean isAnagram = false;

		HashMap<Character, Integer> map = new HashMap<>();

		// Putting all characters of first string into a hashmap with their occurences
		for (char ch : str1.toCharArray()) {

			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else
				map.put(ch, 1);

		}

		for (char ch : str2.toCharArray()) {

			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) - 1);
				isAnagram = true;
			} else
				isAnagram = false;

		}

		System.out.println("The strings are anagram of each other: " + isAnagram);

	}

}
