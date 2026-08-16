package bloco7;

public class exercicio26_Produto {
	private String name;
	private String brand;
	
	public exercicio26_Produto() {
		
	}
	
	public exercicio26_Produto(String name, String brand) {
		this.name = name;
		this.brand = brand;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getName() {return name;}
	public String getBrand() {return brand;}
}
