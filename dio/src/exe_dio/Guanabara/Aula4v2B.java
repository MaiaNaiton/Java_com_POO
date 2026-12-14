package exe_dio.Guanabara;

public class Aula4v2B {
// ustilizar classes dá um pouco mais de trabalho para construir as classes, más depois da classe pronta, pode se criar quantas canetas(objetos) quiser.
    public static void main(String[] args){
                                //Parâmetros do método construtor.
        Aula4v2A c1 = new Aula4v2A("nic", 0.4f, "Amarela", true); //chama a classe
        c1.status();

        System.out.print("\nSeparando as canetas\n");
                                //Modelo,    ponta,     cor,    estado
        Aula4v2A c2 = new Aula4v2A("Mic", 0.35f, "Roxo", false);

        c2.status();


    }
    
}
