package bloco5;

public class exercicio23_main {
	public static void main(String args[]) {
		
		exercicio23_Contacts lista = new exercicio23_Contacts();
		
		lista.setContact("halan", "11999998888");
		lista.setContact("claudio", "00555554444");
		
		lista.listContacts();
		
		lista.searchContactByName("halan");
		
		lista.isInContacts("halan");
		lista.isInContacts("11999998888");
	}
}
