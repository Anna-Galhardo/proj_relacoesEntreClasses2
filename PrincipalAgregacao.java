package relacoesEntreClasses2;


public class PrincipalAgregacao {

	public static void main(String[] args) {
		Departamento departamento = new Departamento("Logistica");
		Empresa empresa = new Empresa("Leve", departamento);
		
		System.out.println("O nome da empresa é: " + empresa.getNome()+ "\nDepartamento: " + departamento.getNome());

	}

}
