package relacoesEntreClasses2;


public class PrincipalComposicao {

	public static void main(String[] args) {
	Livro livro = new Livro("Diário de Anne Frank","Anne Frank");
		
		System.out.println(livro.getTitulo() + "\nAutor:  "+ livro.getAutor());

	}

}


