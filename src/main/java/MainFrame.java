package sistema;

import javax.swing.*;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;

public class MainFrame extends JFrame {

    JComboBox<String> productos;
    JTextField cantidad;

    public MainFrame() {
        setTitle("Sistema de Merma (Sin BD)");
        setSize(500, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        productos = new JComboBox<>(getProductos());
        cantidad = new JTextField(10);

        JButton manual = new JButton("Registrar Manual");
        JButton auto = new JButton("Automático");
        JButton semanal = new JButton("Reporte Semanal");
        JButton mensual = new JButton("Reporte Mensual");

        add(new JLabel("Producto:"));
        add(productos);
        add(new JLabel("Cantidad:"));
        add(cantidad);
        add(manual);
        add(auto);
        add(semanal);
        add(mensual);

        manual.addActionListener(e -> registrar("manual"));
        auto.addActionListener(e -> generarAuto());
        semanal.addActionListener(e -> reporte(7));
        mensual.addActionListener(e -> reporte(30));

        setVisible(true);
    }

    String[] getProductos() {
        return new String[]{
            "CARNE 4:1","LECHUGA SHREDDED","MIXTURA DE PANCAKES","AZUCAR MCCAFE",
            "HUEVOS","SALSA SPICY","PAN DE PAPA","JARABE DE CARAMELO",
            "POUCH MAYONESA LIGHT","TOPPING OREO","PEPINILLOS","PIE DE MANZANA",
            "BASE HELADO VAINILLA","QUESO CHEDDAR","ENGLISH MUFFIN SP",
            "PICO DE GALLO","HUEVO BLANCO DE GALLINA 180","POUCH SWEET BBQ",
            "QUESO BLANCO","PIE DE QUESO","SIROPE PANCAKE","KETCHUP",
            "PAPAS CONGELADAS PRE-FRITAS","CAFE MOLIDO","MCNUGGETS",
            "CRISPY CHICKEN","PAN BRIOCHE","TOMATE","SALCHICHA"
        };
    }

    void registrar(String tipo) {
        try {
            String producto = (String) productos.getSelectedItem();
            int cant = Integer.parseInt(cantidad.getText());

            Merma m = new Merma(producto, cant, tipo, LocalDate.now());
            Archivo.guardar(m.toCSV());

            JOptionPane.showMessageDialog(this, "Guardado");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    void generarAuto() {
        Random r = new Random();

        for (String p : getProductos()) {
            int cant = r.nextInt(5);
            Merma m = new Merma(p, cant, "auto", LocalDate.now());
            Archivo.guardar(m.toCSV());
        }

        JOptionPane.showMessageDialog(this, "Generado automático");
    }

    void reporte(int dias) {
        java.util.List<String> datos = Archivo.leer();
        Map<String, Integer> suma = new HashMap<>();

        LocalDate hoy = LocalDate.now();

        for (String d : datos) {
            String[] parts = d.split(",");
            String prod = parts[0];
            int cant = Integer.parseInt(parts[1]);
            LocalDate fecha = LocalDate.parse(parts[3]);

            if (fecha.isAfter(hoy.minusDays(dias))) {
                suma.put(prod, suma.getOrDefault(prod, 0) + cant);
            }
        }

        StringBuilder r = new StringBuilder("REPORTE\n\n");

        for (String p : suma.keySet()) {
            r.append(p).append(" -> ").append(suma.get(p)).append("\n");
        }

        JOptionPane.showMessageDialog(this, r.toString());
    }
}