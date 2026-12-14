package Calculadora;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculadoraVista vista = new CalculadoraVista("Calculadora");
            CalculadoraModelo modelo = new CalculadoraModelo();
            new CalculadoraControlador(vista, modelo);
        });
    }
}