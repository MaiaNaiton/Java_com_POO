//Exemplo de uso de switch e case
import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args){
        var capturarDados = new Scanner(System.in);
        System.out.print("Escolah:\n 1, 2 ou 3\n->");
        var option = capturarDados.nextInt();

        switch(option){
            case 1:
                System.out.println("Vc digitou 1");break;
            case 2:
                System.out.println("Vc digitou 2");break;
            case 3:
                System.out.println("Vc digitou 3");break;
        }

        capturarDados.close();
    }
}
