package bloco8;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class exercicio31_ClassAnalyzer {
	
	public static void inspecionar(Object obj) {
		
		if (obj == null) {
			System.out.println("Objeto fornecido nulo");
			return;
		}
		
		Class<?> classe = obj.getClass();
		
		System.out.println("Nome da classe: " + classe.getName());
		
		System.out.println("\n\tAtributos");
		
		Field[] campos = classe.getDeclaredFields();
		
		if (campos.length == 0) {
			System.out.println("Essa classe não tem atributos");
			
		} else {
			for (Field campo : campos) {
				System.out.println("\t-" + campo.getType().getSimpleName() + " " + campo.getName() );
			}
		}
		
		System.out.println("\n\tMétodos");
		Method[] metodos = classe.getDeclaredMethods();
		
		if (metodos.length == 0) {
			System.out.println("Essa classe não tem metodos");
			
			
		} else {
			for (Method metodo : metodos) {
				System.out.println("\t- " + metodo.getReturnType().getSimpleName() + " " + metodo.getName()+ "()");
			}
		}
		
	}

	public static void main(String args[]) {
		exercicio30_Aluno al = new exercicio30_Aluno("halan", 8);
		exercicio31_ClassAnalyzer analisador = new exercicio31_ClassAnalyzer();
		analisador.inspecionar(al);
	}
}
