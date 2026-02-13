import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bem-vindo a tabuada de 10!\n");

        while (true){
            System.out.print("Digite um número(Digite 0 para sair): ");
            int num = sc.nextInt();

            if (num == 0) {
                System.out.println("Saindo... até logo!");
                break;
            }

            System.out.println("Tabuada do " + num + ":");
            for (int i = 1; i <= 10; i++) {
                System.out.println("1 x " + num + " = " + num*i);
            }
        }
    }
}