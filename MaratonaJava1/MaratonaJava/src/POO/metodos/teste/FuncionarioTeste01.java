package POO.metodos.teste;

import POO.metodos.dominio.Funcionario;

public class FuncionarioTeste01 {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario();
        funcionario1.nome = "Lucas";
        funcionario1.idade = 28;
        funcionario1.salario = new double[]{2212.12, 3512.37, 5123.43};

        funcionario1.imprimirDados();
        System.out.println();
        funcionario1.mediaSalario();
    }
}
