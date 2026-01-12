package Usecaseclass;
import java.util.HashSet;
public class EmailRegistry {
	

	    private HashSet<String> emailSet;

	    public EmailRegistry() {
	        emailSet = new HashSet<String>();
	    }

	    public void registerEmail(String email) {
	        emailSet.add(email);
	    }

	    public HashSet<String> getRegisteredEmails() {
	        return emailSet;
	    }
	}


