package exe_dio;
/* Desafio Prático 1: Validação de Saque no Caixa (Nível: Aquecimento)
    "Concluído"
Um caixa eletrônico precisa validar uma tentativa de saque antes de liberar o dinheiro.
Entrada:
    Saldo atual da conta (double).
    Valor que o cliente deseja sacar (double).
Regras:
    Se o valor do saque for menor ou igual a 0, exiba "VALOR INVALIDO".
    Se o saque for maior que o saldo disponível, exiba "SALDO INSUFICIENTE".
    Se tudo estiver certo, 
    desconte o valor do saldo e exiba: "SAQUE REALIZADO - Novo saldo: R$ XX.XX" (com 2 casas decimais). */

import java.util.Scanner;

public class Desafio3 {
    public static void main(String[] args){
//entrada de dados do cliente
        var entrada = new Scanner(System.in);
        System.out.print("Valor do Saque R$:");//Simulação de entrada
        double saque = entrada.nextDouble();//valor a ser sacado.
        System.out.print("Valor disponível em conta R$:");
        double conta = entrada.nextDouble();//valor disponível na conta.

        if(saque <= 0){
            System.out.println(" VALOR INVALIDO ");
        }
        else if(saque > conta){
            System.out.println(" SALDO INSUFICIENTE ");
        }
        else{
            conta -= saque; // conta = conta - saque
            System.out.printf("Valor a sacar R$: %.2f\nValor atualizado em conta R$: %.2f",saque, conta);
        }
        entrada.close();

    }
    
}