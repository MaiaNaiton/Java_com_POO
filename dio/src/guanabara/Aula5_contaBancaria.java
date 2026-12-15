//Classe da conta bancária
package guanabara;
import java.util.Scanner;


public class Aula5_contaBancaria {
    private Scanner capture = new Scanner(System.in);

    //atributos: Defininado caracteristicas da conta.  (5 atributos)
    public int numConta;
    protected  String tipoConta;
    public String dono;

    private static  final double TAXA_MENSAL = 20;
    private  boolean taxaStatus;
    private boolean statusC;
    private double saldo = 10;

    //Liberando leitura e modificação para a classe main do programa.
    public boolean getStatus(){
        return this.statusC;
    }
    /* 
    public void setStatus(boolean st){
        this.statusC = st;
    }*/
    public double getSaldo(){
        return this.saldo;
    }

    /*
    public void setSaldo(double sal){
        this.saldo = sal;
    }
    */

    //definindo funções da conta. (5 métodos)
    public void aberturaConta(){           //Métudo usado para registrar uma conta.

        System.out.print("Nome do dono: ");
        this.dono = capture.next();
        System.out.print("Tipo de conta: ");
        this.tipoConta = capture.next();

        if(!tipoConta.equalsIgnoreCase("CP") && !tipoConta.equalsIgnoreCase("CC")){
            System.out.println("Opção inválida");
        }
        else if(tipoConta.equalsIgnoreCase("CP")){
            tipoConta = "CP";
            saldo += 150;
            System.out.println("Conta polpança");
        }
        else{
            System.out.println("Conta corrente");
            tipoConta = "CC";
            saldo += 50;
            }
            
        System.out.println("Saldo: "+this.saldo);
        statusC = true;
        numConta = 1;
        taxaStatus = true;      
    }

    /*Para q haja diferenciação entre o atrubuto e o método:
        atrubuto = statusC
        método = status
     */
    public void status(){
        if (statusC == true){
            System.out.println("conta Ativa");
        }
        else{
            System.out.println("conta inexistente");
        }
    /*  System.out.println("\nConta n°: "+this.numConta);
        System.out.println("Nome: "+this.dono);
        System.out.println("Saldo:"+this.saldo);
        System.out.println("Status: ");*/
    }

    public void deposito(){

        if (this.statusC && taxaStatus != false)// Mesmo que statusC == true
            {
            System.out.print("\nValor do deposito R$: ");
            this.saldo += capture.nextDouble();
        }
        else{
            System.out.println("\nConta inválida");
        }       
    }

    public void sacar(){
        if (this.statusC && saldo > 0 && taxaStatus != false){
            System.out.print("\nValor a sacar R$: ");
            this.saldo -= capture.nextDouble();
        }
        else{
            System.out.println("\nConta inválida!");
        }
    }

    public void mensalidade(){
        System.out.print("\nPagar mensalidade[y/n]: ");
        var pago = capture.next();
        if(!pago.equalsIgnoreCase("Y") && !pago.equalsIgnoreCase("N")){
            System.out.println("Opção inválida");
        }
        else if (pago.equalsIgnoreCase("N")){
            taxaStatus = false;
            System.out.println("Taxa pendente");
        }
        else if (saldo < TAXA_MENSAL){
            System.out.println("Saldo insufuciente!");
        }
        else if (pago.equalsIgnoreCase("Y")){
            taxaStatus = true;
            this.saldo -= TAXA_MENSAL;
            System.out.println("Mensalidade paga");
        }
    }

    void fecharConta(){
        if(saldo != 0){
            System.out.println("\nEfeturar a retirada dos valoes em conta para fechamento da mesma.");
        }
        else{
            statusC = false;
        }
    }


}
