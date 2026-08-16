package bloco3;

import java.util.ArrayList;

public class exercicio09_TaskManager {
	private ArrayList<String> tasks;
	
	public exercicio09_TaskManager() {
		this.tasks = new ArrayList<>();
	}
	
	public void setTask(String task) {
		this.tasks.add(task);
	}
	
	public void removeTask(int taskId) {
		tasks.remove(taskId - 1);
	}
	
	public void listTask() {
		int index = 1;
		for (String task : tasks) {
			System.out.println(index + " - " + task);
			index++;
		}
	}
}
