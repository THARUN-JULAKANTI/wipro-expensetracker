package For;

public class Countdig {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int n = 12345;
	        int count = 0;

	        while (n != 0) {
	            count++;
	            n /= 10;
	        }

	        System.out.println("Digits = " + count);

	}

}
