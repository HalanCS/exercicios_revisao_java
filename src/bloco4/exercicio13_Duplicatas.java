package bloco4;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.Collection;

public class exercicio13_Duplicatas {
	
	public static <T> void listCollection(Collection<T> collection) {
		for (T item : collection) {
			System.out.println(item);
		}
	}
	public static void main(String args[]) {
		List<Integer> duplicatas = new ArrayList<>();
		
		Set<Integer> numeros = new HashSet<>();
		
		duplicatas.add(1);
		duplicatas.add(1);
		duplicatas.add(2);
		duplicatas.add(2);
		duplicatas.add(3);
		duplicatas.add(3);
		
		for (Integer d : duplicatas) {
			numeros.add(d);
		}
		System.out.println("Lista com duplicatas");
		listCollection(duplicatas);
		
		System.out.println("\nLista sem duplicatas");
		listCollection(numeros);
	}
}
