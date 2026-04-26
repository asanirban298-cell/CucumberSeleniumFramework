package programs;

import java.util.PriorityQueue;

public class FindKthLargestElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 25, 655, 786, 3, 6, 75 };
		int k = 3;
		String[] strArr = { "S1", "S17", "S145", "S2", "S999", "S45" };

		PriorityQueue<Integer> pq = new PriorityQueue<>();
		PriorityQueue<String> strPq = new PriorityQueue<>();

		for (int n : arr) {

			pq.add(n);
			System.out.println("Current queue: " + pq);
			if (pq.size() > k) {
				System.out.println("Removed from queue: " + pq.poll());
			}
		}
		System.out.println("The " + k + "th largest element is " + pq.peek());

		for (String str : strArr) {

			strPq.add(str);
			System.out.println("Current string queue: " + strPq);
			if (strPq.size() > k) {
				System.out.println("Removed from string queue: " + strPq.poll());
			}
		}
		System.out.println("The " + k + "th largest string is " + strPq.peek());
	}

}
