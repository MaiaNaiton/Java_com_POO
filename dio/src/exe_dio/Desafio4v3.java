package exe_dio;
//Versão final do Desafio 4 - concluído
import java.util.Scanner;

public class Desafio4v3 {
    public static void main(String[] args){
//Entrada de dados
        var entrada = new Scanner(System.in);
        //Simulando entrada 
        System.out.print("Operação:");
        String opera = entrada.next();

//Validação de entrada de operação, evitando erros de digitação.
        if(!opera.equals("PIX") && !opera.equals("TED")){
            System.out.println("MODALIDADE INVÁLIDA");
        }
        else{
            System.out.print("Valor da transferência R$:");
            double valor = entrada.nextDouble();
            if(valor <= 0){
                System.out.print("Valor inválido");
            }
            else if(opera.equals("TED")){
                valor += 10;
                System.out.printf("Valor trasnferido R$: %.2f",valor);
            }
            else{
                System.out.printf("Valor trasnferído R$: %.2f",valor);
            }
        }
        
        entrada.close();
    }
}