package POO.metodos.dominio;

public class Funcionario {
    public String nome;
    public int idade;
    public double[] salario;

    public void imprimirDados() {
        if (salario == null) {
            return;
        }
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        for (double v : salario) {
            System.out.println("Salario: R$" + v);
        }
    }

    public void mediaSalario() {
        if (salario == null) {
            return;
        }
        double total = 0;
        for (double v : salario) {
            total = total + v;
        }
        double mediaTotal = total / salario.length;
        System.out.printf("Média salarial: R$%.2f%n", mediaTotal);
    }

}
