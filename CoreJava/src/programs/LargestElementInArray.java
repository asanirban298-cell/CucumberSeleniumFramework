package programs;

public class LargestElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {25897,6555,786,34,6,75};
		int largest=arr[0];
		
		
		for(int i = 0; i<arr.length-1;i++) {
			
			if(arr[i]>largest) {
				
				largest = arr[i];
				
			}
			
		}
		System.out.println(largest);

	}

}
