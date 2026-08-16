package bloco7;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class exercicio28_ReversePhrase {
	public static void main(String args[]) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Digite uma frase: ");
		String phrase = scan.nextLine();
		scan.close();
		
		String[] words = phrase.split("\\s+");
		
		Deque<String> reverse = new ArrayDeque<>();
		
		for (String word : words) {
			reverse.add(word);
		}
		System.out.println(reverse);
	}
}
