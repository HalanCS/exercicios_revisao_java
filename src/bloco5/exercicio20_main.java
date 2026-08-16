package bloco5;

public class exercicio20_main {
	public static void main(String args[]) {
		
		exercicio20_Contacts lista = new exercicio20_Contacts();
		
		lista.setContact("halan", "11999998888");
		lista.setContact("claudio", "00555554444");
		
		lista.listContacts();
		
		lista.searchContactByName("halan");
	}
}
