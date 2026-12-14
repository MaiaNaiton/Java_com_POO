//Exercício de criação de "class"
package exe_dio.Guanabara;
/*   Rascunho:
        String fabricante;
        String modelo;
        int cilindrada;
        double fipe;
        boolean partida;
        boolean chaveNaIgn; */

public class MotosB {
    public static void main(String[] args){
        
        MotosA moto1 = new MotosA();
    //Especificando atributos da moto
        moto1.fabricante = " Yamaha";
        moto1.modelo = " Mt-03";
        moto1.cilindrada = 321;
        moto1.fipe = 32.568;
    //O que é impresso no terminal são as funções/métodos
        moto1.caracteristica();
        moto1.funcionamento();
    }
}
