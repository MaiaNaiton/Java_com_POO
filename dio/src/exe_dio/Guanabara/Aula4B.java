package exe_dio.Guanabara;

/*    tipos de chamada de atributo:
    a1.setModelo("JavaModelo"); Método de acesso "set".
    a1.getCor();  método de acesso "get".
    a1.modelo = "JavaModelo" Acessa diretamente o atributo
*/

//métodos do programa = executável
public class Aula4B {
    public static void main(String[] args){
        Aula4A a1 = new Aula4A();

        a1.modelo ="Java";//Chamada simples
        
        a1.setPonta(0.7f);//Chamada modificadora
        a1.setCor("azul");
        a1.tampada = true;

        a1.status();

        //Chamada de atributos privados deve se usar o método "get" como ilustrado a baixo em ponta e cor.
        //System.out.println("Tenho uma caneta "+ a1.modelo + "\n-Ponta: "+ a1.getPonta() +"\n-Cor:"+ a1.getCor());
    }
    
}