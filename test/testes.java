package test;

import model.Cliente;
import model.ResultadoAnalise;
import service.AnalisadorCredito;

public class testes {
    public static void main(String[] args) {

        AnalisadorCredito analisador = new AnalisadorCredito();

        int passed = 0;
        int failed = 0;

        Cliente c1 = new Cliente("1", "Teste", 30, 2000, 12, 100, true);
        ResultadoAnalise r1 = analisador.analisar(c1);

        if (r1.getPoliticaAplicada().equals("politica_1"))
            passed++;
        else
            failed++;

        Cliente c2 = new Cliente("2", "Teste", 35, 2000, 12, 400, false);
        ResultadoAnalise r2 = analisador.analisar(c2);

        if (r2.getPoliticaAplicada().equals("politica_2"))
            passed++;
        else
            failed++;

        Cliente c3 = new Cliente("3", "Teste", 25, 1000, 12, 700, false);
        ResultadoAnalise r3 = analisador.analisar(c3);

        if (r3.getPoliticaAplicada().equals("politica_3"))
            passed++;
        else
            failed++;

        Cliente c4 = new Cliente("4", "Teste", 30, 2000, 3, 700, false);
        ResultadoAnalise r4 = analisador.analisar(c4);

        if (r4.getPoliticaAplicada().equals("politica_4"))
            passed++;
        else
            failed++;

        Cliente c5 = new Cliente("5", "Teste", 30, 3000, 12, 700, false);
        ResultadoAnalise r5 = analisador.analisar(c5);

        if (r5.getPoliticaAplicada().equals("politica_5"))
            passed++;
        else
            failed++;

        System.out.println("Resultado dos testes");
        System.out.println("Passaram: " + passed);
        System.out.println("Falharam: " + failed);
    }
}
