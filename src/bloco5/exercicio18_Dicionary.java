package bloco5;

import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

public class exercicio18_Dicionary {
	
	public static void main(String args[]) {
		
		Map<String, String> dicionario = new HashMap<>();
		
		dicionario.put("eu", "i");
		dicionario.put("escrevi", "wrote");
		dicionario.put("esse", "this");
		dicionario.put("código", "code");
		dicionario.put("hoje", "today");
		
		System.out.println("Digite uma palavra");
		try(Scanner scan = new Scanner(System.in)){
			String w = scan.nextLine();
			if (dicionario.containsKey(w)) {
				System.out.println("A tradução de " + w + " é " + dicionario.get(w));
			} else {
				System.out.println("A palavra digitada não existe no dicionario");
				
			}
		}
		
	}
	
	
}