package guanabara.Aula7_UEC;
/*
Ultra emoji combat
    perfil do lutador: */

public class Classe_lutador {  //9 Atributos
    private String nome, nacionalidade, categoria;
    private int idade;
    private float peso, altura;
    private int vitorias, derrotas, empates;

//Métodos especiais. Liberando acesso a os atributos privados.

        //Método Especiais - construtor criado
    public Classe_lutador (String no, String na, int id, float pe, float al,
            int vi, int de, int em) {
        this.nome = no;
        this.nacionalidade = na;
        this.idade = id;
        this.setPeso(pe); //Se não o cálculo da categoria não entra.
        this.altura = al;
        this.vitorias = vi;
        this.derrotas = de;
        this.empates = em;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String no){
        this.nome = no;
    }
    public String getNacionalidade(){
        return nacionalidade;
    }
    public void setNacionalidade(String nc){
        this.nacionalidade = nc;
    }
    public int getIdade(){
        return idade;
    }
    public void setIdade(int id){
        this.idade = id;
    }
    public float getAltura(){
        return altura;
    }
    public void setAltura(float alt){
        this.altura = alt;
    }
    public float getPeso(){
        return peso;
    }
    public void setPeso(float ps){
        this.peso = ps;
        setCategoria();
    }
    public String getCategoria(){
        return categoria;
    }

    //Relcionando o peso com a categoria do lutador.
    private void setCategoria(){
        if(this.peso < 52){
            categoria = "Inválida";
        }
        else if(this.peso <= 70.3){
            categoria = "leve";
        }
        else if(this.peso <= 83.9){
            categoria = "Medio ligeiro";
        }
        else if(this.peso <= 115.6){
            categoria = "Pesado";
        }
        else{
            categoria = "Inválida";
        }
    }
    public int getVitorias(){
        return vitorias;
    }
    public void setVitorias(int vit){
        this.vitorias = vit;
    }
    public int getDerrotas(){
        return derrotas;
    }
    public void setDerrotas(int der){
        this.derrotas = der;
    }
    public int getEmpates(){
        return empates;
    }
    public void setEmpates(int emp){
        this.empates = emp;
    }

    //Métodos públicos
    public void ganhaLuta(){
        setVitorias(getVitorias() + 1);// O mesmo que ( vitoria = vitoria + 1).
    }
    public void perderLuta(){
        setDerrotas(getDerrotas() + 1);
    }
    public void emptarLuta(){
        setEmpates(getEmpates() + 1);
    }
    public void apresentar(){
        System.out.println("Lutador: "+getNome());
        System.out.println("Originario de "+this.nacionalidade);
        System.out.println(this.idade + " Anos");
        System.out.println(this.altura +" de altura");
        System.out.println("Pesando: "+this.peso+"Kg");
        System.out.println("Categoria: "+this.categoria);
        System.out.println(this.vitorias+" Vitórias\n"+this.derrotas+" Derrotas\n"+this.empates+" Empates");
    }
    public void status(){
        System.out.println(getNome());
        System.out.println(getNacionalidade());
        System.out.println(getIdade());
        System.out.println(getAltura());
        System.out.println(getPeso());
        System.out.println(getCategoria());
        System.out.println(getVitorias());
        System.out.println(getDerrotas());
        System.out.println(getEmpates());
    }

}
