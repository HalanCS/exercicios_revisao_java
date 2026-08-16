package bloco3;

import java.util.Scanner;

public class exercicio10_main {
	public static void main(String args[]) {
		
		Scanner scan = new Scanner(System.in);
		exercicio10_SortNumbers sorter = new exercicio10_SortNumbers();
		
		System.out.println("Selecione quantos números serão sorteados");
		int n = scan.nextInt();
		
		for(int i = 0; i < n; i++) {
			System.out.println("Digite um número (" + (i+1) + "/" + n+ ")");
			sorter.setNumber(scan.nextInt());
		}
		sorter.sortingNumbers();
		
		scan.close();
	}
}
