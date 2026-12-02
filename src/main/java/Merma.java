package sistema;

import java.time.LocalDate;

public class Merma {
    String producto;
    int cantidad;
    String tipo;
    LocalDate fecha;

    public Merma(String producto, int cantidad, String tipo, LocalDate fecha) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.tipo = tipo;
        this.fecha = fecha;
    }

    public String toCSV() {
        return producto + "," + cantidad + "," + tipo + "," + fecha;
    }
}