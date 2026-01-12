package Usecaseclass;
import java.util.Scanner;
public class Marksmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        MarksManager marksManager = new MarksManager();

	        System.out.print("Enter number of subjects: ");
	        int n = sc.nextInt();

	        for (int i = 1; i <= n; i++) {
	            System.out.print("Enter marks for subject " + i + ": ");
	            int mark = sc.nextInt();
	            marksManager.addMark(mark);
	        }

	        System.out.println("Marks scored by the student:");
	        System.out.println(marksManager.getAllMarks());

	        sc.close();
	    }
	}

