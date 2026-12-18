package guanabara.Aula7_UEC;

public class Main {
    public static void main(String[] args) { //Usando vetores para configurar cada lutador
        Classe_lutador l[] = new Classe_lutador[6];

        l[0] = new Classe_lutador("Nio", "USA", 32, 73.2f, 1.73f, 9, 0, 0);
        l[1] = new Classe_lutador("Guizão", "Australia", 20, 91.3f, 1.89f, 6, 3, 2);
        l[2] = new Classe_lutador("Maykon", "Alemanha", 38, 82.4f, 1.67f, 3, 4, 5);
        l[3] = new Classe_lutador("Naiton", "Brasil", 32, 75.2f, 1.73f, 5, 1, 2);


        l[1].apresentar();


    }
    
    
}
