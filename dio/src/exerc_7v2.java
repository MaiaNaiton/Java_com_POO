/*Escreva um código que o usuário entre com um primeiro número, 
um segundo número maior que o primeiro e escolhe entre a opção par e impar, 
com isso o código deve informar todos os números pares ou ímpares 
(de acordo com a seleção inicial) no intervalo de números informados, 
incluindo os números informados e em ordem decrescente; */

//Exercício concluído!
import java.util.Scanner;

public class exerc_7v2 {
    public static void main(String[] args){
        var capture = new Scanner(System.in);//Abertura Scanner
//Entrada de dados
        System.out.print("Digite um número:");
        var num1 = capture.nextInt();
        System.out.print("Digite um n° maior:");
        var num2 = capture.nextInt();

//Processamento de dados
        if(num1 >= num2){
            System.out.println("Opção inválida, o segundo número deve ser maior que o primeiro!");
        }
        else{
            System.out.print("Digite\n 1: par\n 2: ímpar\n->");
            var opc = capture.nextInt();
            if(opc != 1 && opc != 2){
                System.out.print("Opção inválida, escolha 1 = par, 2 = ímpar.");
            }
            else{ // Contagem em ordem crescente: "for(var conte = num1; conte <= num2; conte++)""
                for(var conte = num2; conte >= num1; conte--){
                    if(opc == 1 && conte % 2 == 0){
                        System.out.printf(" %d ",conte);
                    }
                    else if(opc == 2 && conte % 2 != 0){
                        System.out.printf("%d ", conte);
                    }
                }
            }
        }
        capture.close(); //Fechamento Scanner
    }
}
