package programs;

public class FibonacciSequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 10;
		int next;
		int first = 0;
		int second = 1;
		
		for(int i = 1;i<=n;i++) {
			
			System.out.print(first+" ");
			next = first+second;
			first = second;
			second = next;
			
		}
		
	}

}
