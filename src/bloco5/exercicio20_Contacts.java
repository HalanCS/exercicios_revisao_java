package bloco5;

import java.util.HashMap;
import java.util.Map;

public class exercicio20_Contacts {
	Map<String, String> contacts;
	
	public exercicio20_Contacts() {
		this.contacts = new HashMap<>();
	}
	
	public void setContact(String name, String number) {
		this.contacts.put(name, number);
	}
	
	public void searchContactByName(String name) {
		System.out.println(contacts.get(name));
	}
	
	public void listContacts() {
		for (Map.Entry<String, String> contact : contacts.entrySet()) {
			System.out.println(contact.getKey() + ": " + contact.getValue());
		}
	}
}
