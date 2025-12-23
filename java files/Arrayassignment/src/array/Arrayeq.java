package array;

public class Arrayeq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {1, 2, 3};
	        int[] b = {1, 2, 3};
	        boolean isEqual = true;

	        if (a.length != b.length) {
	            isEqual = false;
	        } else {
	            for (int i = 0; i < a.length; i++) {
	                if (a[i] != b[i]) {
	                    isEqual = false;
	                    break;
	                }
	            }
	        }

	        if (isEqual) {
	            System.out.println("Arrays are equal");
	        } else {
	            System.out.println("Arrays are not equal");
	        }

	}

}
