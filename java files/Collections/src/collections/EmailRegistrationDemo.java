package collections;
import java.util.Set;
import java.util.TreeSet;
public class EmailRegistrationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  System.out.println(" EMAIL REGISTRATION SYSTEM ");

	        // TreeSet removes duplicates + sorts
	        Set<String> emails = new TreeSet<>();

	        emails.add("praveen@gmail.com");
	        emails.add("kumar@gmail.com");
	        emails.add("john@gmail.com");
	        emails.add("praveen@gmail.com"); // duplicate
	        emails.add("satish@gmail.com");

	        System.out.println("Registered Emails (Sorted):");
	        for (String email : emails) {
	            System.out.println(email);
	        }

	        System.out.println("\nTotal Registered Users: " + emails.size());
	}

}
