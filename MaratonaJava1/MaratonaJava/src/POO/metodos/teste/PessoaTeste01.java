package POO.metodos.teste;

import POO.metodos.dominio.Pessoa;

public class PessoaTeste01 {
    public static void main(String[] args) {
        Pessoa lucas = new Pessoa();

        lucas.setNome("Lucas");
        lucas.setIdade(28);
        lucas.imprime();

        System.out.println("Meu nome é " + lucas.getNome() + " e tenho " + lucas.getIdade() + " anos");
    }
}
