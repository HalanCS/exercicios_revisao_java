import java.util.Scanner;

public class exercicio1_Calculadora {
	public static void main(String args[]) {
		System.out.println("Digite as 3 notas do aluno: ");
		
		try(Scanner scan = new Scanner(System.in)){
				
		
			float[] notas = new float[3];
			float media = 0;
			
			for (int i = 0; i < notas.length; i++) {
				notas[i] = scan.nextFloat();
				if (notas[i] < 0 || notas[i] > 10) {
					throw new IllegalStateException("A nota deve estar entre 0 e 10");
				} 
				media += notas[i];
			}
			media /= notas.length;
			
			if (media >= 7) {
				System.out.printf("Media: %.2f, APROVADO", media);
			} else if (media >= 5 && media < 7) {
				System.out.printf("Media: %.2f, RECUPERAÇÃO", media);
			} else {
				System.out.printf("Media: %.2f, REPROVADO", media);
			}
			
			
		}
	}
}