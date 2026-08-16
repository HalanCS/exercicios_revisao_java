import java.util.Scanner;

public class exercicio2_Tabuada {
	public static void main(String args[]) {
		System.out.println("Digite um número inteiro");
		
		try (Scanner scan = new Scanner(System.in)) {
			int fator = scan.nextInt();
			
			for (int i = 1; i < 10; i++) {
				System.out.println(fator + "x" + i + " = " + fator*i);
			}
		}
		
	}
}