package bloco4;

import java.util.Set;
import java.util.HashSet;

public class exercicio14_UniqueEmails {
	
	public static void main(String args[]) {
		
		Set<String> emails = new HashSet<>();
		
		emails.add("halan.sousa@aluno.ifsp.edu.br");
		emails.add("halan.sousa@aluno.ifsp.edu.br");
		emails.add("maria.machado@aluno.ifsp.edu.br");
		
		// ao inves de conferir pelo tamanho do HashSet, reutilizei o método que havia criado anteriormente
		exercicio13_Duplicatas.listCollection(emails);
		
		
	}
	
}
