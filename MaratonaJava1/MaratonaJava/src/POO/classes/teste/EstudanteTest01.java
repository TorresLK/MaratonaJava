package POO.classes.teste;

import POO.classes.dominio.Estudante;

public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        estudante1.nome = "Lucas";
        estudante1.idade = 28;
        estudante1.sexo = 'M';

        estudante2.nome = "João";
        estudante2.idade = 23;
        estudante2.sexo = 'M';

        System.out.println("Nome: " + estudante1.nome);
        System.out.println("Idade: " + estudante1.idade);
        System.out.println("Sexo: " + estudante1.sexo);

        System.out.println("--------------");

        System.out.println("Nome: " + estudante2.nome);
        System.out.println("Idade: " + estudante2.idade);
        System.out.println("Sexo: " + estudante2.sexo);
    }
}
