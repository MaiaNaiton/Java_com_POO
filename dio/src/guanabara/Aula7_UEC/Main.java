package guanabara.Aula7_UEC;

public class Main {
    public static void main(String[] args) { //Usando vetores para configurar cada lutador
        Classe_lutador l[] = new Classe_lutador[6];

        l[0] = new Classe_lutador("menino", "Americano", 19, 75.2f, 1.72f, 6, 1, 2);
        l[1] = new Classe_lutador("Bilu-bilu", "Brasileiro", 22, 71.3f, 1.73f, 7, 0, 2);

        l[1].apresentar();


    }
    
    
}
