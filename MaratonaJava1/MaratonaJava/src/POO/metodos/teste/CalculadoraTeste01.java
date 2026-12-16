package POO.metodos.teste;

import POO.metodos.dominio.Calculadora;

public class CalculadoraTeste01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.somaDoisNumeros();
        System.out.println();
        calculadora.subtraiaDoisNumeros();
    }
}
