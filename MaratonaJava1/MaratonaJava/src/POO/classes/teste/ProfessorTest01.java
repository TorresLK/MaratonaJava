package POO.classes.teste;

import POO.classes.dominio.Professor;

public class ProfessorTest01 {
    public static void main(String[] args) {
        Professor professor1 = new Professor();

        professor1.nome = "Zani Mariano";
        professor1.idade = 49;
        professor1.sexo = 'M';
        professor1.materia = "Geografia";

        System.out.println("Nome: " + professor1.nome);
        System.out.println("Idade: " + professor1.idade);
        System.out.println("Sexo: " + professor1.sexo);
        System.out.println("Matéria: " + professor1.materia);
        System.out.println("\n");
        System.out.println("Nome: " + professor1.nome + "\nIdade: " + professor1.idade + "\nSexo: " + professor1.sexo + "\nMatéria: " + professor1.materia);
    }
}