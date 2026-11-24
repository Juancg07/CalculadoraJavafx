package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraTest {

    Calculadora calculadora = new Calculadora();

    @Test
    public void probarSuma() {
        assertEquals(10.6, calculadora.sumar(5.4, 5.2), 0.0001);
    }

    @Test
    public void probarResta() {
        assertEquals(3, calculadora.restar(8, 5), 0.0001);
    }

    @Test
    public void probarMultiplicacion() {
        assertEquals(56, calculadora.multiplicar(7, 8), 0.0001);
    }

    @Test
    public void probarDivision() {
        assertEquals(4.3, calculadora.dividir(8.6, 2), 0.0001);
    }

    @Test
    public void probarDivisionEntreCero() {
        assertThrows(ArithmeticException.class,
                () -> calculadora.dividir(5, 0));
    }
}
