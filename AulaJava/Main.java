import java.util.Scanner;
import java.text.Normalizer;
import java.util.regex.Pattern;

public class Main {
    
    public static void main(String[] args) {
        // System.out.println("Olá, Mundo!");
        // System.out.println("Atalho - sysout");
        // String nome = "Leonardo";
        // int idade = 30;
        // double altura = 1.75;
        // boolean aluno = true;
        // System.out.println("Olá, bem-vindo de volta " + nome);
        // System.out.println("Você tem " + idade + " anos!");
        // System.out.println(aluno);

        // Scanner scanner  = new Scanner(System.in);
        // System.out.println("Digite seu nome:");
        // String nome = scanner.nextLine();
        // System.out.println("Olá, " + nome);
        

        Scanner scanner  = new Scanner(System.in);
        // System.out.println("Digite seu nome:");
        // String nome = scanner.nextLine();
        // System.out.println("Digite sua idade:");
        // int idade = scanner.nextInt();
        // System.out.println("Digite sua cidade:");
        // String cidade = scanner.nextLine();
        // System.out.println("Me chamo " + nome + " tenho " + idade + " anos e sou de " + cidade + "!");
        System.out.println("Digite sua idade:");
        int idade = scanner.nextInt();
        if (idade >= 18){
            System.out.println("Voce é maior de idade");
        } else{
            System.out.println("Você é menor de idade");
        }

        scanner.close();
        

        
    }
}
