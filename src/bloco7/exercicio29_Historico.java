package bloco7;

import java.util.LinkedList;
import java.util.List;

public class exercicio29_Historico {
	private List<String> historico;
	private int indiceAtual;

	public exercicio29_Historico() {
		this.historico = new LinkedList<>();
		this.indiceAtual = -1;
	}
	
	public void visitar(String url) {
		if (indiceAtual < historico.size()-1) {
			historico.subList(indiceAtual + 1, historico.size()).clear();
		}
		
		historico.add(url);
		indiceAtual++;
		System.out.println("Visitando" + url);
	}
	
	public void voltar() {
		if (indiceAtual > 0) {
			indiceAtual--;
			System.out.println("Voltando para página anterior");
			historico.get(indiceAtual);
			
		} else {
			System.out.println("Não há página Anterior");
		}
		
	}
	
	public void avancar() {
		if (indiceAtual < historico.size()-1) {
			indiceAtual++;
			System.out.println("Avançando para: "+ historico.get(indiceAtual));
		} else {
			System.out.println("Não há pagina posterior");
		}
	}
	
	public void paginaAtual() {
		if (indiceAtual >= 0 && indiceAtual < historico.size()) {
			System.out.println("Página Atual: " + historico.get(indiceAtual));
		} else {
			System.out.println("Nenhuma pagina aberta no momento");
		}
	}
}