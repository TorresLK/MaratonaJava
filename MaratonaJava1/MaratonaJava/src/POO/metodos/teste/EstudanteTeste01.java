package POO.metodos.teste;

import POO.metodos.dominio.Estudante;

public class EstudanteTeste01 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        estudante1.nome = "Lucas";
        estudante1.idade = 28;
        estudante1.sexo = 'M';

        estudante2.nome = "Erika";
        estudante2.idade = 28;
        estudante2.sexo = 'F';

        estudante1.informacoesEstudante();
        estudante2.informacoesEstudante();
    }
}
