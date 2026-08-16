package bloco5;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class exercicio19_FrequenceCounter {
	public static void main(String args[]) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Digite um pequeno texto");
		
		String text = scan.nextLine();
		scan.close();

		String[] words = text.toLowerCase().split("\\s+");
		
		Map<String, Integer> counter = new HashMap<>();
		
		for (String word : words){
			int frequence = counter.getOrDefault(word, 0);
			counter.put(word, frequence + 1);
		}
		
		// Map não implementa a interface Iterable
		for (Map.Entry<String, Integer> entry : counter.entrySet()) {
			String word = entry.getKey();
			Integer f = entry.getValue();
			
			System.out.println("A palavra " + word + " aparece " + f +" vezes");
		}
		
		
	}
}
