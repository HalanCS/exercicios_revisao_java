package bloco5;

import java.util.LinkedHashMap;
import java.util.Map;

public class exercicio21_Storage {
	public static void main(String args[]) {
		
		Map<Integer, String> products = new LinkedHashMap<>();
		
		products.put(1, "coroa");
		products.put(2, "manopla");
		products.put(3, "catraca");
		products.put(4, "cassste");
		products.put(5, "câmbio");
		
		for (Map.Entry<Integer, String> product : products.entrySet()) {
			System.out.println("Código: " + product.getKey() + " | Produto: " + product.getValue());
		}
	}
}
