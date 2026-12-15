package arrays;

public class Array01 {
    public static void main(String[] args) {
        String[] nome = new String[4];
        nome[0] = "Lucas";
        nome[1] = "Erika";
        nome[2] = "João";
        nome[3] = "Gabriel";

        for (int i = 0; i < nome.length; i++) {
            System.out.println((i + 1) + "° Nome: " + nome[i]);
        }
    }
}