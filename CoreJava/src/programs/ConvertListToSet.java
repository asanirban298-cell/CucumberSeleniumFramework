package programs;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConvertListToSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = new ArrayList<>();
		list.add("Anirban");
		list.add("Sayani");
		list.add("Anirban");

		Set<String> set = new HashSet<>(list);
		System.out.println("The converted list is " + set);

		// Set to List conversion

		List<String> list2 = new ArrayList<>(set);
		System.out.println("The converted set is " + list2);

	}

}
