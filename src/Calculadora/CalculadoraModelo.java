package Calculadora;

public class CalculadoraModelo {

    public CalculadoraModelo() {
    }

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("El segundo número debe ser distinto de cero para esta operación");
        }
        return a / b;
    }

    public int modulo(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("El segundo número debe ser distinto de cero para esta operación");
        }
        return a % b;
    }
}