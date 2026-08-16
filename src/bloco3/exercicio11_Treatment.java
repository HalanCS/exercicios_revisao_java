package bloco3;
import java.util.LinkedList;

public class exercicio11_Treatment {
	private LinkedList<String> queue;
	
	public exercicio11_Treatment() {
		this.queue = new LinkedList<>();
	}
	
	/**
	 * 
	 * @param name  of the costumer
	 */
	public void costumerIn(String name) {
		this.queue.add(name);
	}
	
	/**
	 * Insert the costumer in the first place
	 * @param name of the costumer
	 */
	public void costumerPriorityInd(String name) {
		this.queue.addFirst(name);
	}
	
	/**
	 * Remove the first costumer
	 */
	public void costumerOut() {
		this.queue.removeFirst();
	}
	
	public void listQueue() {
		System.out.println("Begin of queue");
		for (String costumer : queue) {
			System.out.printf("\t%s\n", costumer);
		}
		System.out.println("End of Queue");
	}
	
	
	

}
