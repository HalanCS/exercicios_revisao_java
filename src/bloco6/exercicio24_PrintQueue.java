package bloco6;

import java.util.LinkedList;

import java.util.Queue;

public class exercicio24_PrintQueue {
	public static void main(String args[]) {
		Queue<String> printer = new LinkedList<>();
		
		printer.add("Documento1.pdf");
		printer.add("photo.png");
		printer.add("graphic.jpg");
		printer.add("Doc2.pdf");
		printer.add("Relatorio.pdf");
		
		System.out.println("Documentos na fila: " + printer);
	
		while (!printer.isEmpty()) {
			String doc = printer.poll();
			System.out.println("Imprimindo " + doc);
		}
	}
}
