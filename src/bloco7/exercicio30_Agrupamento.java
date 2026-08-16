package bloco7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class exercicio30_Agrupamento {
	Map<String, List<exercicio30_Aluno>> notasPorAluno = new HashMap<>();
	
	public void setAprovado(exercicio30_Aluno al) {
		String faixa;
		if (al.getNota() >= 7.0) {
			faixa = "Aprovados";
		} else if (al.getNota() >= 5.0){
			faixa = "Recuperação";
		} else {
			faixa = "Reprovado";
		}
		
		notasPorAluno.computeIfAbsent(faixa, k -> new ArrayList<>()).add(al);
	}
}
