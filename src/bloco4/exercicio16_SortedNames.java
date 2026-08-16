package bloco4;

import java.util.Set;
import java.util.TreeSet;

public class exercicio16_SortedNames {
	public static void main(String args[]) {
		
		Set<String> names = new TreeSet<>();
		
		names.add("William");
		names.add("Amanda");
		names.add("Yago");
		names.add("Hélio");
		names.add("Bianca");
		names.add("Witzel");
		names.add("Semantico");
		
		exercicio13_Duplicatas.listCollection(names);
		
	}
}
