package exe_dio.Guanabara;
//Aula 3 - Configurando visibilidade de atributo e método.

public class Aula3B {
    public static void main(String[] args){
        //Chamando os atributos que estão dentro de classe
        Aula3A caneta = new Aula3A(); //Class = Aula3A
        caneta.modelo = "Bic";
        caneta.cor = "Azul";
        //caneta.ponta = "0.4f";
        caneta.carga = 85;
        caneta.status();
        caneta.tampada();
        caneta.rabiscar();
    }
}
