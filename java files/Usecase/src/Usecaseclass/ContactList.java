package Usecaseclass;
import java.util.ArrayList;
public class ContactList {
	 private ArrayList<String> contacts;

	    public ContactList() {
	        contacts = new ArrayList<String>();
	    }

	    public void addContact(String name) {
	        contacts.add(name);
	    }

	    public ArrayList<String> getContacts() {
	        return contacts;
	    }
}
