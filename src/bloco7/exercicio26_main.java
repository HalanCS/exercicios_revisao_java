package bloco7;

public class exercicio26_main {
	public static void main(String args[]) {
		
		exercicio26_CategoryProducts catalogo = new exercicio26_CategoryProducts();
		
        catalogo.addProductToCategory("Eletrônicos", new exercicio26_Produto("Smartphone", "Samsung"));
        catalogo.addProductToCategory("Eletrônicos", new exercicio26_Produto("Notebook", "Dell"));

        catalogo.addProductToCategory("Livros", new exercicio26_Produto("Clean Code", "Robert Martin"));
        catalogo.addProductToCategory("Livros", new exercicio26_Produto("Refatoração", "Martin Fowler"));

        catalogo.addProductToCategory("Esportes", new exercicio26_Produto("Bola de Futebol", "Nike"));
        catalogo.addProductToCategory("Esportes", new exercicio26_Produto("Raquete de Tênis", "Wilson"));
        
        catalogo.listByCategory("Livros");
        catalogo.listByCategory("Esportes");
		
	}
}
