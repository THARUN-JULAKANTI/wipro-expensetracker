package Usecaseclass;
import java.util.Scanner;
public class Contactmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        ContactList contactList = new ContactList();

	        System.out.print("Enter number of contacts: ");
	        int n = sc.nextInt();
	        sc.nextLine(); 

	        for (int i = 1; i <= n; i++) {
	            System.out.print("Enter contact name " + i + ": ");
	            String name = sc.nextLine();
	            contactList.addContact(name);
	        }

	        System.out.println("Contact List:");
	        System.out.println(contactList.getContacts());

	        sc.close();

	}

}





