package sistema;

import java.io.*;
import java.util.*;

public class Archivo {

    static String FILE = "mermas.csv";

    public static void guardar(String texto) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(texto + "\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String> leer() {
        List<String> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lista.add(linea);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}