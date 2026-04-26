package programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 13, 45, 65, 65, 78, 13 };
		LinkedHashSet<Integer> set = new LinkedHashSet<>();

		for (int num : numbers) {

			set.add(num);

		}

		System.out.println(set);

	}

}
