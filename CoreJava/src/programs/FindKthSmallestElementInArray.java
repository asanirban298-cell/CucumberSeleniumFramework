package programs;

import java.util.Collections;
import java.util.PriorityQueue;

public class FindKthSmallestElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 25, 6555, 786, 3, 6, 75 };
		int k = 6;

		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

		for (int n : arr) {

			pq.add(n);
			System.out.println("Current queue: " + pq);
			if (pq.size() > k) {
				System.out.println("Removed from queue: " + pq.poll());
			}
		}
		System.out.println("The " + k + "th smallest element is " + pq.peek());

	}

}
