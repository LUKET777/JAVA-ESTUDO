import java.util.Scanner;

public class variaveis {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String resposta = leitor.nextLine();

        int idade = 21;
        double altura = 1.75;
        String nome = "Lucas";
        boolean estudando = true;

        int daqui = idade * 2;

        System.out.println(idade);
        System.out.println(altura);
        System.out.println(nome);
        System.out.println(estudando);
        System.out.println(daqui);
    }
}
