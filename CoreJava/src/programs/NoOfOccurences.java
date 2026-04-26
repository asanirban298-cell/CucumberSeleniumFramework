package programs;

import java.util.Arrays;
import java.util.HashMap;

public class NoOfOccurences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1 = "Massachussetts";

		// Using ASCII Frequency array
		boolean isAnagram = false;

		int[] c = new int[256];

		for (char ch : str1.toCharArray()) {

			c[ch]++;

		}

		for (int i = 0; i < c.length; i++) {

			if (c[i] > 0) {

				System.out.println("Number of occurences of " + (char) i + ": " + c[i]);

			}

		}

		// Using HashMap

		HashMap<Character, Integer> hashMap = new HashMap<>();

		for (char ch : str1.toCharArray()) {

			if (hashMap.containsKey(ch)) {

				hashMap.put(ch, hashMap.get(ch) + 1);
			} else
				hashMap.put(ch, 1);

		}

		System.out.println(hashMap);

	}

}
