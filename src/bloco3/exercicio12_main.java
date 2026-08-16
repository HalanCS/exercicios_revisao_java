package bloco3;

public class exercicio12_main {
	public static void main(String args[]) {
		exercicio12_CitiesList roteiroViagem = new exercicio12_CitiesList();
		
		roteiroViagem.setCity("Santana de Parnaíba");
		roteiroViagem.setCity("Itu");
		roteiroViagem.setCity("Bananal");
		
		roteiroViagem.lookForCity("Itu");
	}
}
