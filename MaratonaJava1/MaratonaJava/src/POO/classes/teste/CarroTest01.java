package POO.classes.teste;

import POO.classes.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Volkswagen Gol";
        carro1.modelo = "G5 1.0";
        carro1.ano = 2012;

        carro2.nome = "Toyota Corolla";
        carro2.modelo = "XEi 2.0";
        carro2.ano = 2020;

        System.out.println("Carro1");
        carro1.exibirResultado();
        System.out.println("Carro2");
        carro2.exibirResultado();

    }
}