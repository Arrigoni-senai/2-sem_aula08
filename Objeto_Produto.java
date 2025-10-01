package aula09_2semestre;

public class Objeto_Produto {

	public static void main(String[] args) {

		Produto produto1 = new Produto ("Detergente", 2.30);
		Produto produto2 = new Produto ("Paçoquinha", 1.25);
		Produto produto3 = new Produto ("Coca Cola", 8.99);
		
		produto1.exibirInformacoes();
		produto2.exibirInformacoes();
		produto3.exibirInformacoes();
		
	}

}
