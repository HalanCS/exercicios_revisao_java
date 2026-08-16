package bloco7;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class exercicio26_CategoryProducts {
	private Map<String, List<exercicio26_Produto>> catalog;
	
	public exercicio26_CategoryProducts() {
		this.catalog = new HashMap<>();
	}
	
	public void setCatalog(String category, List<exercicio26_Produto> products) {
		this.catalog.put(category, products);
	}
	
	public void addProductToCategory(String category, exercicio26_Produto product) {
		this.catalog.putIfAbsent(category, new ArrayList<>());
		
		this.catalog.get(category).add(product);
	}
	
	public void listByCategory(String category) {
		List<exercicio26_Produto> produtos = this.catalog.get(category);
		
		if(produtos != null) {
			System.out.println("\nProdutos da categoria " + category + "\n");
			for (exercicio26_Produto produto : produtos) {
				System.out.println("Produto: " + produto.getName() + " | Marca: " + produto.getBrand());
			}
		}
	}
}
