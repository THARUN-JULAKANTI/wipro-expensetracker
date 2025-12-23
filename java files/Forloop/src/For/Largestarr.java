package For;

public class Largestarr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {10, 45, 23, 89, 5};
	        int max = a[0];

	        for (int i = 1; i < a.length; i++) {
	            if (a[i] > max)
	                max = a[i];
	        }

	        System.out.println("Largest = " + max);

	}

}
