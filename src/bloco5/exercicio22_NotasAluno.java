package bloco5;

import java.util.Map;
import java.util.TreeMap;

public class exercicio22_NotasAluno {
	public static void main(String args[]) {
		
		Map<String, Double> alunos = new TreeMap<>();
		
		alunos.put("João", 9.5);
		alunos.put("Márcio", 8.4);
		alunos.put("Silmara", 6.5);
		alunos.put("Cristiana", 4.0);
		alunos.put("Carlos", 9.5);
		
		for (Map.Entry<String, Double> aluno : alunos.entrySet()) {
			System.out.println("Aluno: " + aluno.getKey() + " | Nota: " + aluno.getValue());
		}
	}
}
