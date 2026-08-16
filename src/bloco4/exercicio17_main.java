package bloco4;

import java.util.Set;
import java.util.TreeSet;

public class exercicio17_main {
	public static void main(String args[]) {
		
		Set<exercicio17_Produto> produtos = new TreeSet<>();
		produtos.add(new exercicio17_Produto("secador", 120));
		produtos.add(new exercicio17_Produto("chapinha", 150));
		produtos.add(new exercicio17_Produto("escova", 50));
		produtos.add(new exercicio17_Produto("pente", 20));
		
		exercicio13_Duplicatas.listCollection(produtos);
	}
}
