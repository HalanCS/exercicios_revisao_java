package bloco3;
import java.util.ArrayList;

public class exercicio12_CitiesList {
	private ArrayList<String> cities;
	
	public exercicio12_CitiesList() {
		this.cities = new ArrayList<>();
	}
	
	public void setCity(String city) {
		this.cities.add(city);
	}
	
	public void lookForCity(String city) {
		if(cities.contains(city)) { 
			System.out.println(city + " está no roteiro, cidade n: " + (this.cities.indexOf(city)+1));
		} else {
			System.out.println(city + " não está no roteiro");
		}
	}
}
