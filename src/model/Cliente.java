package model;

public class Cliente {
    
    private final String id;
    private final String nome;
    private final int idade;
    private final double renda;
    private final int mesesRelacionamento;
    private final int score;
    private final boolean inadimplente;

    public Cliente(String id, String nome, int idade, double renda,
            int mesesRelacionamento, int score, boolean inadimplente) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.renda = renda;
        this.mesesRelacionamento = mesesRelacionamento;
        this.score = score;
        this.inadimplente = inadimplente;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getRenda() {
        return renda;
    }

    public int getMesesRelacionamento() {
        return mesesRelacionamento;
    }

    public int getScore() {
        return score;
    }

    public boolean isInadimplente() {
        return inadimplente;
    }
}
