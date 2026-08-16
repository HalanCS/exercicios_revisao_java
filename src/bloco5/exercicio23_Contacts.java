package bloco5;

import java.util.HashMap;
import java.util.Map;

public class exercicio23_Contacts {
	Map<String, String> contacts;
	
	public exercicio23_Contacts() {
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
	
	public <I>void isInContacts(I item) {
		
		if (contacts.containsKey(item)) {
			System.out.println("Pessoa já cadastrada");
		} else if (contacts.containsValue(item)) {
			System.out.println("Essa valor ja esta na agenda");
		}
	}
}
