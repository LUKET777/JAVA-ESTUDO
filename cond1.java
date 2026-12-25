import java.util.Scanner;

public class cond1 {
    public static void main(String[] args) {
        Scanner Leitor = new Scanner(System.in);
        System.out.println("Digite sua nota: ");

        int nota = Leitor.nextInt();
        if (nota >= 9) {
            System.out.println("Excelente com A");
        } 
        else if (nota >= 7) {
            System.out.println("Aprovado");
        } 
        else if (nota <= 6) {
            System.out.println("Reprovado");
        } 
        else {
            System.out.println("REPROVADO");
        }
    }
    
}
