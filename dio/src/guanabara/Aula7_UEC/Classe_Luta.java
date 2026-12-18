package guanabara.Aula7_UEC;

//Classe específica para lutas.
public class Classe_Luta {
    private Classe_lutador desafiado;
    private Classe_lutador desafiante;
    private int rounds;
    private boolean aprovado;

    //Métodos público
            //Verificando se lutadores indicados podem lutar
    public void marcarLuta(Classe_lutador l1, Classe_lutador l3){
        if(!l1.getCategoria().equals(l3.getCategoria())){
            System.out.println("Os lutadores são de categorias diferentes.");
            this.aprovado = false;
            this.desafiado = l1;
            this.desafiante = l3;
        }
        else if(l1 != l3){
            this.aprovado = true;
            this.desafiado = l1;
            this.desafiante = l3;
            System.out.println("Luta marcada!");
        }
    }
    //TODO:Parei a construção aqui!
    public void lutar(){
        if(this.aprovado){
            System.out.println("---Desafiante---");
            this.desafiante.apresentar();
            System.out.println("---Desafiado---");
            this.desafiado.apresentar();
        }
        else{
            System.out.println("Não haverá luta");
        }
    }
    //Métodos especiais
    public Classe_lutador getDesafiado() {
        return desafiado;
    }
    public void setDesafiado(Classe_lutador desafiado) {
        this.desafiado = desafiado;
    }
    public Classe_lutador getDesafiante() {
        return desafiante;
    }
    public void setDesafiante(Classe_lutador desafiante) {
        this.desafiante = desafiante;
    }
    public int getRounds() {
        return rounds;
    }
    public void setRounds(int rounds) {
        this.rounds = rounds;
    }
    public boolean isAprovado() {
        return aprovado;
    }
    public void setAprovado(boolean aprovado) {
        this.aprovado = aprovado;
    }
    
    
}
