package array;

public class Removedup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {1, 2, 2, 3, 4, 4, 5};
	        int[] temp = new int[a.length];
	        int k = 0;

	        for (int i = 0; i < a.length; i++) {
	            boolean isDuplicate = false;

	            for (int j = 0; j < i; j++) {
	                if (a[i] == a[j]) {
	                    isDuplicate = true;
	                    break;
	                }
	            }

	            if (!isDuplicate) {
	                temp[k++] = a[i];
	            }
	        }

	        System.out.println("Array after removing duplicates:");
	        for (int i = 0; i < k; i++) {
	            System.out.print(temp[i] + " ");
	        }

	}

}
