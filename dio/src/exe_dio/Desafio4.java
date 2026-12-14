package exe_dio;
/*Desafio Prático 2: Tarifação de Transferência — PIX vs TED (Nível: Intermediário)

Um módulo financeiro corporativo calcula o custo total de uma operação conforme a modalidade escolhida.

Entrada:
    Modalidade (String — aceita exatamente "PIX" ou "TED", respeitando maiúsculas).
    Valor da transferência (double).
Regras:
    Para "PIX", a taxa é R$ 0.00.
    Para "TED", soma-se uma taxa fixa de R$ 10.00.
    Se a modalidade não for nenhuma das duas, exiba "MODALIDADE INVALIDA".
    Se o valor for menor ou igual a 0, exiba "VALOR INVALIDO".
    Se estiver tudo válido, exiba: "TOTAL A PAGAR: R$ XX.XX". */
import java.util.Scanner;

public class Desafio4 {
    public static void main(String[] args){
//Entrada de dados
        var entrada = new Scanner(System.in);
        //Simulando entrada 
        System.out.print("Operação:");
        String opera = entrada.next();
        System.out.print("Valor da transferência R$:");
        double valor = entrada.nextDouble();

//Validação de entrada
        if(opera.equals("PIX") && valor > 0){
            System.out.printf("Total a pagar R$:%.2f", valor);
        }
        else if(opera.equals("TED") && valor > 0){
            double taxa = 10;
            valor += taxa;
            System.out.printf("Total a pagar R$:%.2f", valor);
        }
        else if(valor <= 0){
            System.out.print("VALOR INVÁLIDO");
        }
        else{
            System.out.println("MODALIDADE INVÁLIDA");
        }

        entrada.close();
    }
}