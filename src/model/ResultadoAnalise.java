package model;

public class ResultadoAnalise {

    private final String id;
    private final String nome;
    private final String resultado;
    private final String politicaAplicada;
    private final String motivo;

    public ResultadoAnalise(String id, String nome, String resultado,
                            String politicaAplicada, String motivo) {
        this.id = id;
        this.nome = nome;
        this.resultado = resultado;
        this.politicaAplicada = politicaAplicada;
        this.motivo = motivo;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getResultado() { return resultado; }
    public String getPoliticaAplicada() { return politicaAplicada; }
    public String getMotivo() { return motivo; }
}
