package bloco3;

public class Teste {
	public static void main (String args[]) {
		exercicio09_TaskManager toDo = new exercicio09_TaskManager();
		
		toDo.setTask("Fazer café da manhã");
		toDo.setTask("Trabalhar");
		toDo.setTask("Reunião");
		
		toDo.removeTask(3);
		
		toDo.listTask();
	}
}