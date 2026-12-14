// if, else -  Treinando teste lógicos com condições.
import java.util.Scanner;

public class Condicionais {
    public static void main(String[] args){
        var capture = new Scanner(System.in);

        System.out.println("Escolha o tipo da conta:\nCC = conta corrente\nCP = conta polpança");
        var donoDaconta = capture.next();
            //.equals... seria equivalente a (DonoDaconta == "CC"/"CP")
        if(donoDaconta.equalsIgnoreCase("CC") || donoDaconta.equalsIgnoreCase("CP")){
            if(donoDaconta.equalsIgnoreCase("CC")){
                System.out.print("Conta corrente crianda com sucesso!");
            }
            else{
                System.out.print("Conta polpança crianda com sucesso!");
            }
        }else{
            System.out.println("Opção inválida");
        }

        capture.close();
    }
}
