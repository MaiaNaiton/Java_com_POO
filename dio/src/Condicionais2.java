// Uso de Switch, case.
import java.util.Scanner;

public class Condicionais2 {
    public static void main(String[] args){
        var capture = new Scanner(System.in);
        System.out.print("Digite o valor correspondente a sua solicitação:\n 1-cadastrar\n 2-logar\n 3-sair\n ->");
        var escolha = capture.nextInt();

        switch(escolha){
            case 1:
                System.out.println("Seguindo para cadastro ...");
            break;
            case 2:
                System.out.println("Seguir para loguin...");
            break;
            case 3:
                System.out.println("Seguir para exit...");
            break;
            default:
                System.out.println("Opção inválida!");
        }

        capture.close();
    }
}
