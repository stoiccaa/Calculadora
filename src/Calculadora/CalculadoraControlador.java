package Calculadora;

public class CalculadoraControlador {

    private final CalculadoraVista vista;
    private final CalculadoraModelo modelo;

    public CalculadoraControlador(CalculadoraVista vista, CalculadoraModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        this.vista.addSumarListener(e -> calcular("+"));
        this.vista.addRestarListener(e -> calcular("−"));
        this.vista.addMultiplicarListener(e -> calcular("×"));
        this.vista.addDividirListener(e -> calcular("÷"));
        this.vista.addModuloListener(e -> calcular("%"));
        this.vista.addLimpiarListener(e -> vista.limpiar());
    }

    private void calcular(String operacion) {
        String s1 = vista.getPrimerNumero().trim();
        String s2 = vista.getSegundoNumero().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            vista.setError("Introduce los dos números");
            return;
        }

        int num1, num2;
        try {
            num1 = Integer.parseInt(s1);
            num2 = Integer.parseInt(s2);
        } catch (NumberFormatException ex) {
            vista.setError("Introduce números enteros válidos");
            return;
        }

        if ((operacion.equals("÷") || operacion.equals("%")) && num2 == 0) {
            vista.setError("El segundo número debe ser distinto de cero para esta operación");
            return;
        }

        int resultado = switch (operacion) {
            case "+" -> modelo.sumar(num1, num2);
            case "−" -> modelo.restar(num1, num2);
            case "×" -> modelo.multiplicar(num1, num2);
            case "÷" -> modelo.dividir(num1, num2);
            case "%" -> modelo.modulo(num1, num2);
            default -> 0;
        };

        vista.setResultado("Resultado: " + resultado);
    }
}