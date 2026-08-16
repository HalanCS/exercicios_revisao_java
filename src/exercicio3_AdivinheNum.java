import java.util.Random;
import java.util.Scanner;

public class exercicio3_AdivinheNum {
	public static void main(String args[]) {
		Random random = new Random();
		int numero = random.nextInt(100) + 1;
		int guess = 0;
		Scanner scan = new Scanner(System.in);
		
		do {
				System.out.println("Digite um número inteiro de 1 a 100: ");
				guess = scan.nextInt();
				
				if (guess > numero) {
					System.out.println("Chute mais baixo");
				} else if (guess < numero) {
					System.out.println("Chute mais alto");
				}
			} while (guess  != numero);
		System.out.printf("Seu chute %d, numero %d, voce acertou", guess, numero);
		
		scan.close();
	}
}