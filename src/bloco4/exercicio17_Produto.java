package bloco4;

public class exercicio17_Produto implements Comparable<exercicio17_Produto> {
	
	private String nome;
	private double preco;
	
	public exercicio17_Produto(String nome, double preco) {
		this.nome = nome;
		this.preco = preco;
	}
	
	@Override
	public String toString() {
		return "Produto: " + nome + " | Preço : R$ " + preco;
	}
	
	@Override
	
	// criacao da comparacao baseada em preco
	public int compareTo(exercicio17_Produto other) {
		// TODO Auto-generated method stub
		return Double.compare(this.preco, other.preco);
	}

}
