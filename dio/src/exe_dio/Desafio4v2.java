package exe_dio;
import java.util.Scanner;

public class Desafio4v2 {
    public static void main(String[] args){
//Entrada de dados
        var entrada = new Scanner(System.in);
        //Simulando entrada 
        System.out.print("Operação:");
        String opera = entrada.next();

//Validação de entrada
        if(opera.equals("PIX")){
            System.out.print("Valor da transferência R$:");
            double valor = entrada.nextDouble();
            if(valor <= 0){
                System.out.print("VALOR INVÁLIDO");
            }
            else{
                System.out.printf("Total a pagar R$:%.2f", valor);
            }
        }
        else if(opera.equals("TED")){
            System.out.print("Valor da transferência R$:");
            double valor = entrada.nextDouble();
            if(valor <= 0){
                System.out.print("VALOR INVÁLIDO");
            }
            else{
                double taxa = 10;
                valor += taxa;
                System.out.printf("Total a pagar R$:%.2f", valor);
            }
        }
        else{
            System.out.println("MODALIDADE INVÁLIDA");
        }
        
        entrada.close();
    }
}