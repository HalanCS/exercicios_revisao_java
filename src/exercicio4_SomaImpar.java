import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class exercicio4_SomaImpar {
	public static void main (String args[]) {
		
		System.out.println("Digite um número inteiro: ");
		try (Scanner scan = new Scanner(System.in)) {
			Integer n = scan.nextInt();
			
			List<Integer> numbers = new ArrayList<>();
			
			for (int i = 1; i <= n; i++) {
				numbers.add(i);
			}
			
			Integer sum = 0;
			
			for (Integer number : numbers) {
				if (number % 2 != 0) {
					sum += number;
					System.out.println(number + " é impar");
				}
			}
			System.out.println("A soma de todos os ímpares é " + sum);
		}
	}
}