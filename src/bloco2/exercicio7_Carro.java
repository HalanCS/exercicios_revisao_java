package bloco2;

public class exercicio7_Carro extends exercicio7_Veiculo {
	private int numeroDePortas;
	
	public exercicio7_Carro() {
		super();
	}
	
	public exercicio7_Carro(String marca, String modelo, int numeroDePortas) {
		super(marca, modelo);
		this.numeroDePortas = numeroDePortas;
	}
	
	public int getNumeroDePortas() { return numeroDePortas;	}
	
	public void setNumeroDePortas(int numeroDePortas) {
		this.numeroDePortas = numeroDePortas;
	}
	
	@Override
	public String toString() {
		return super.toString() + ", Portas: " + numeroDePortas;
	}
	
}
