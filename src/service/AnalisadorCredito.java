package service;

import model.Cliente;
import model.ResultadoAnalise;

public class AnalisadorCredito {

    private static final int MIN_SCORE = 500;
    private static final double MIN_RENDA = 1500.0;
    private static final int MIN_MESES = 6;

    public ResultadoAnalise analisar(Cliente c) {

        // politicas
        if (c.isInadimplente()) {
            return new ResultadoAnalise(
                    c.getId(), c.getNome(),
                    "REPROVADO",
                    "politica_1",
                    "Inadimplência ativa");
        }

        if (c.getScore() < MIN_SCORE) {
            return new ResultadoAnalise(
                    c.getId(), c.getNome(),
                    "REPROVADO",
                    "politica_2",
                    "Score insuficiente");
        }

        if (c.getRenda() < MIN_RENDA) {
            return new ResultadoAnalise(
                    c.getId(), c.getNome(),
                    "REPROVADO",
                    "politica_3",
                    "Renda abaixo do mínimo");
        }

        if (c.getMesesRelacionamento() < MIN_MESES) {
            return new ResultadoAnalise(
                    c.getId(), c.getNome(),
                    "REPROVADO",
                    "politica_4",
                    "Relacionamento insuficiente");
        }

        return new ResultadoAnalise(
                c.getId(), c.getNome(),
                "APROVADO",
                "politica_5",
                "Aprovação padrão");
    }
}
