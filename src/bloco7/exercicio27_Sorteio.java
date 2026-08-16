package bloco7;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class exercicio27_Sorteio {
	List<String> name;
	
	public exercicio27_Sorteio() {
		this.name = new ArrayList<>();
	}
	
	public void setName(String nome) {
		this.name.add(nome);
	}
	
	public void listNames() {
		for (String name : this.name) {
			System.out.println(name);
		}
	}
	
	public void sortNames() {
		Set<String> names = new HashSet<>(this.name);
		
		
		if (names.size() <= 3) {
			System.out.println("Nomes Sorteados: " + names);
		} else {
			List<String> l = new ArrayList<>(names);
			System.out.println(l);
			Set<String> nomesSorteados = new HashSet<>();
			
			Random rand = new Random();
			int inicialSize = l.size();
			
			while(inicialSize - l.size() < 3) {
				int index = rand.nextInt(l.size());
				nomesSorteados.add(l.get(index));
				l.remove(index);
			}
			System.out.println("Nomes sorteados: " + nomesSorteados);
			/*
			*/
		}
	}
}
