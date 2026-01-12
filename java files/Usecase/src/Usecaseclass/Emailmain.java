package Usecaseclass;
import java.util.Scanner;

public class Emailmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        EmailRegistry emailRegistry = new EmailRegistry();

	        System.out.print("Enter number of emails: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        for (int i = 1; i <= n; i++) {
	            System.out.print("Enter Email ID: ");
	            String email = sc.nextLine();
	            emailRegistry.registerEmail(email);
	        }

	        System.out.println("Registered Email IDs:");
	        System.out.println(emailRegistry.getRegisteredEmails());

	        sc.close();
	    }
	}

