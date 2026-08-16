package bloco2;

public class exercicio7_Moto extends exercicio7_Veiculo {
	private int cilindradas;
	
	public exercicio7_Moto() {
		super();
	}
	
	public int getCilindradas() {
		return cilindradas;
	}
	
	public void setCilindradas(int cilindradas) {
		this.cilindradas = cilindradas;
	}
	
	@Override
	public String toString() {
		return super.toString() + ", Cilindradas: " + cilindradas;
	}
}
