import model.Cliente;
import model.ResultadoAnalise;
import service.AnalisadorCredito;
import util.ProcessadorCSV;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        String input = "data/clientes_analise.csv";
        String output = "output/resultado.csv";

        ProcessadorCSV csv = new ProcessadorCSV();
        AnalisadorCredito analisador = new AnalisadorCredito();

        List<Cliente> clientes = csv.lerClientes(input);
        List<ResultadoAnalise> resultados = new ArrayList<>();

        for (Cliente c : clientes) {
            resultados.add(analisador.analisar(c));
        }

        csv.escreverResultados(output, resultados);

        System.out.println("arquivo gerado: " + output);
    }
}
