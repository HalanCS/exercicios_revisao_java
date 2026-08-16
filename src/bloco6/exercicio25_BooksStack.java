package bloco6;

import java.util.ArrayDeque;
import java.util.Deque;

public class exercicio25_BooksStack {
	public static void main(String args[]) {
		Deque<String> stack = new ArrayDeque<>();
		
		stack.push("Livro1");
		stack.push("Livro2");
		stack.push("Livro3");
		
		System.out.println(stack);
		
		stack.pop();
		
		System.out.println(stack);
	}
}
