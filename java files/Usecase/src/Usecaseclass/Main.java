package Usecaseclass;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     Scanner sc = new Scanner(System.in);

	     
	        AttendenceTracker attendanceTracker = new AttendenceTracker();

	   
	        System.out.print("Enter number of employees marking attendance: ");
	        int n = sc.nextInt();

	        for (int i = 1; i <= n; i++) {
	            System.out.print("Enter employee ID " + i + ": ");
	            int id = sc.nextInt();
	            attendanceTracker.markAttendance(id);
	        }
	        System.out.println("\nEmployees present today:");
	        System.out.println(attendanceTracker.getPresentEmployees());

	        sc.close();
	    }
	}


