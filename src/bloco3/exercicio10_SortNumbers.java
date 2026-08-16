package bloco3;

import java.util.ArrayList;

public class exercicio10_SortNumbers {
	
	private ArrayList<Integer> numbers;
	
	public exercicio10_SortNumbers() {
		this.numbers = new ArrayList<>();
	}
	
	/**
	 * @param number 
	 */
	public void setNumber(Integer number) {
		this.numbers.add(number);
	}
	
	/**
	 * 
	 * @param quantidy of numbers to be sorted
	 */
	public void sortingNumbers() {
		
		this.numbers.sort(null);
		
		for (Integer number : numbers) {
			System.out.printf("%d ", number);
		}
	}
}
