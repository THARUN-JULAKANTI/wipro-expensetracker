package array;

public class Secondlargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {10, 45, 20, 8, 30};
	        int largest = a[0];
	        int secondLargest = a[0];

	        for (int i = 1; i < a.length; i++) {
	            if (a[i] > largest) {
	                secondLargest = largest;
	                largest = a[i];
	            } else if (a[i] > secondLargest && a[i] != largest) {
	                secondLargest = a[i];
	            }
	        }

	        System.out.println("Second largest = " + secondLargest);

	}

}
