package exe_dio;
//Canculadora de Juros compostos 
//Desafio concluído

import java.util.Scanner;

public class Desafio5 {
    public static void main(String[] args){
        var entrada = new Scanner(System.in);
    //Entrada de dados
        System.out.print("Valor inicial R$:");
        double inicial = entrada.nextDouble();
        System.out.print("Quantos meses: ");
        int meses = entrada.nextInt();

    //Processamento e saída
        if(inicial <= 0 || meses <= 0){
            System.out.print("DADOS INVÁLIDO");
        }
        else{
            for(var mes = 1; mes <= meses; mes++){
                inicial *= 1.01; //Processamento: 1.01 = valor do juros.
                System.out.printf("Mês:%d\nInvestimento R$:%.2f\n",mes, inicial);
            }
        }
        entrada.close();
    }
}
