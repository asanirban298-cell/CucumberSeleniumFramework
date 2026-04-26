package programs;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class FindDuplicatesInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = { 13, 45, 65, 65, 78, 13 };

		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		ArrayList<Integer> duplicates = new ArrayList<Integer>();

		for (int n : numbers) {

			if (!set.add(n) == true) {
				duplicates.add(n);
			} else
				set.add(n);

		}

		System.out.println(duplicates);
		System.out.println(set);

	}

}
