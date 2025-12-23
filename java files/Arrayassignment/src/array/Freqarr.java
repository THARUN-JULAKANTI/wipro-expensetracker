package array;

public class Freqarr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {1, 2, 2, 3, 1};
	        boolean[] visited = new boolean[a.length];

	        for (int i = 0; i < a.length; i++) {
	            if (visited[i]) continue;

	            int count = 1;
	            for (int j = i + 1; j < a.length; j++) {
	                if (a[i] == a[j]) {
	                    visited[j] = true;
	                    count++;
	                }
	            }

	            System.out.println(a[i] + " occurs " + count + " times");
	        }

	}

}
