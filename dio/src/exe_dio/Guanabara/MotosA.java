//Exercício de criação de "class"
package exe_dio.Guanabara;
//Motos e suas características 

public class MotosA { // 6 atributos
    String fabricante;
    String modelo;
    int cilindrada;
    double fipe;
    boolean partida = true;
    boolean chaveNaIgn = true;

    void caracteristica(){ // 3 métodos/procedimento/função
        System.out.println("Modelo"+ this.modelo);
        System.out.println("Fabricante:"+ this.fabricante);
        System.out.println(this.cilindrada+ "cc");
        System.out.println("Valor de tabela R$:"+ this.fipe);
    }
    void funcionamento(){
        if(this.chaveNaIgn == true && this.partida == true){
            System.out.println("Ligar");
        }
        else{
            System.out.println("Desligada");
        }
    }
}
