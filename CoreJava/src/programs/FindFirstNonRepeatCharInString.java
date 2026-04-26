package programs;

import java.util.HashMap;
import java.util.LinkedHashSet;

public class FindFirstNonRepeatCharInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1 = "massachussetts";

		// Using hashmap
		HashMap<Character, Integer> map = new HashMap<>();

		for (char ch : str1.toCharArray()) {

			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else
				map.put(ch, 1);

		}

		for (char ch : str1.toCharArray()) {

			if (map.get(ch) == 1) {
				System.out.println(ch);
				break;
			}

		}

		// Using frequency array

		int[] freq = new int[256];

		for (char ch : str1.toCharArray()) {

			freq[ch - 'a']++;

		}

		for (char ch : str1.toCharArray()) {

			if (freq[ch - 'a'] == 1) {

				System.out.println(ch);
				break;

			}

		}

	}

}
