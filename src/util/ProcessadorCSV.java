package util;

import model.Cliente;
import model.ResultadoAnalise;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProcessadorCSV {

    public List<Cliente> lerClientes(String caminho) throws IOException {

        List<Cliente> clientes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {

            br.readLine();
            String linha;

            while ((linha = br.readLine()) != null) {

                String[] col = linha.split(",");

                Cliente c = new Cliente(
                        col[0],
                        col[1],
                        Integer.parseInt(col[2]),
                        Double.parseDouble(col[3]),
                        Integer.parseInt(col[4]),
                        Integer.parseInt(col[5]),
                        Boolean.parseBoolean(col[6]));

                clientes.add(c);
            }
        }

        return clientes;
    }

    public void escreverResultados(String caminho, List<ResultadoAnalise> resultados)
            throws IOException {

        new File("output").mkdirs();

        try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(caminho), "UTF-8");
                BufferedWriter bw = new BufferedWriter(writer)) {

            bw.write('\uFEFF');

            bw.write("id;Nome;Resultado;PoliticaAplicada;Motivo");
            bw.newLine();

            for (ResultadoAnalise r : resultados) {

                bw.write(String.join(";",
                        r.getId(),
                        r.getNome(),
                        r.getResultado(),
                        r.getPoliticaAplicada(),
                        r.getMotivo()));

                bw.newLine();
            }
        }
    }

}
