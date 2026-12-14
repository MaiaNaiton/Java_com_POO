//Usando as duas estruturas - "Dsenvolvendo um Menu de seleção".
//Validação de cadastro e loguin para restringir acesso aos menores de idade.
import java.util.Scanner;

public class Condicional3 {
    public static void main(String[] args){
        var capture = new Scanner(System.in);
        System.out.print("Menu de seleção:\n1-Cadastrar\n2-logar\n3-cancelar\n->");
        var opc = capture.nextInt();

        switch(opc){
            case 1: //Opção Cadastrar

                System.out.print("Cadastrar\nNome:");
                var nomeC = capture.next();
                System.out.print("\nidade:");
                var idadeC = capture.nextInt();
                System.out.print("\nTelefone:");
                var tel = capture.next();           
                if(idadeC < 18){
                    System.out.printf("Nome:%s, idade:%d, Tel %s, \nVocê é menor de idade. Acesso negado!",nomeC, idadeC, tel);
                }
                else{
                    System.out.printf("Nome:%s, idade:%d, Tel %s, \nCadastrado com sucesso!",nomeC, idadeC, tel);
                }
            break;
            case 2: //Logar
                System.out.print("Logar\nNome:");
                var nome = capture.next();
                System.out.print("\nidade:");
                var idade = capture.nextInt();
                System.out.printf("Olá %s de %d anos.\nEntrando...",nome, idade);
            break;
            default:
                System.out.println("Cancelado!");
                break;
        }
       
        capture.close();
    }
}
