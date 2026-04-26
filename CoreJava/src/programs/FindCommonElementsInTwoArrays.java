package programs;

import java.util.HashMap;

public class FindCommonElementsInTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 13, 45, 65, 65, 78, 13 };
		int[] numbers2 = { 13, 45, 64, 76, 100, 13 };

		HashMap<Integer, Integer> map = new HashMap<>();

		for (int e : numbers) {

			if (map.containsKey(e)) {
				map.put(e, map.get(e) + 1);
			} else
				map.put(e, 1);

		}

		for (int e : numbers2) {

			if (map.containsKey(e)) {
				System.out.println("The common element is " + e);
			}

		}

	}

}
