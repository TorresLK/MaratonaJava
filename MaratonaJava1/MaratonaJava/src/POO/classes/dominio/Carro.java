package POO.classes.dominio;

public class Carro {
    public String nome;
    public String modelo;
    public int ano;

    public void exibirResultado(){
        System.out.println("Nome do Carro: " + this.nome);
        System.out.println("Modelo do Carro: " + this.modelo);
        System.out.println("Ano do Carro: " + this.ano);
        System.out.println();
    }
}
