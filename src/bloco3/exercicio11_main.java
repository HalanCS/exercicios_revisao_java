package bloco3;

public class exercicio11_main {
	public static void main(String args[]) {
		
		exercicio11_Treatment atendimento = new exercicio11_Treatment();
		
		atendimento.costumerIn("Halan");
		atendimento.costumerIn("Alana");
		atendimento.costumerIn("Duda");
		atendimento.costumerIn("Naiany");
		atendimento.costumerIn("Ana Clara");
		
		atendimento.listQueue();
		
		atendimento.costumerOut();
		atendimento.costumerOut();
		
		atendimento.listQueue();
		
		atendimento.costumerPriorityInd("Halan");
		
		atendimento.listQueue();
	}
}
