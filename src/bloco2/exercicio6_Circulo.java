package bloco2;

public class exercicio6_Circulo {
	private double raio;
	
	public exercicio6_Circulo() {
		
	}
	
	public double getRaio() {
		return raio;
	}
	
	public void setRaio(double raio) {
		if (raio <= 0) {
			throw new IllegalArgumentException("O raio deve ser maior do que zero");
		}
		this.raio = raio;
	}
	
	/**
	 * 
	 * @return The value of the circular area
	 */
	public double calcularArea() {
		double pi = Math.PI;
		
		double area = pi*raio*raio;
		
		return area;
	}
}
