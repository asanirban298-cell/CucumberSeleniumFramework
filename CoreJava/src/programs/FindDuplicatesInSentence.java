package programs;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FindDuplicatesInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Hi, I am Hritik and I am a programmer.";
		name = name.replace(".", " ");
		String[] arr = name.trim().split(" ");

		HashMap<String, Integer> map = new HashMap<>();

		for (String str : arr) {

			if (map.containsKey(str)) {
				map.put(str, map.get(str) + 1);

			} else
				map.put(str, 1);

		}

		// Using keySet() - set of only keys of map
		Set<String> set = map.keySet();

		for (String str : set) {

			if (map.get(str) > 1) {
				System.out.println(str);
			}

		}

		// Using entrySet() - set of key,value pair of map
		Set<Map.Entry<String, Integer>> entrySet = map.entrySet();
		for (Map.Entry<String, Integer> entry : entrySet) {

			if (entry.getValue() > 1) {
				System.out.println(entry.getKey());
			}

		}

	}

}
