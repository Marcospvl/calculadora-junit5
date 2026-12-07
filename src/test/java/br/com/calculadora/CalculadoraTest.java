package br.com.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes da classe Calculadora")
class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    // ============ SOMA ============
    @Test
    @DisplayName("Soma de dois números positivos")
    void somaPositivos() {
        assertEquals(8, calc.somar(5, 3));
    }

    @Test
    @DisplayName("Soma de números negativos")
    void somaNegativos() {
        assertEquals(-8, calc.somar(-5, -3));
    }

    @Test
    @DisplayName("Soma com zero")
    void somaComZero() {
        assertEquals(5, calc.somar(5, 0));
    }

    // ============ SUBTRAÇÃO ============
    @Test
    @DisplayName("Subtração de positivos")
    void subtracaoPositivos() {
        assertEquals(2, calc.subtrair(5, 3));
    }

    @Test
    @DisplayName("Subtração gerando negativo")
    void subtracaoNegativos() {
        assertEquals(-8, calc.subtrair(-5, 3));
    }

    @Test
    @DisplayName("Subtração com zero")
    void subtracaoComZero() {
        assertEquals(5, calc.subtrair(5, 0));
    }

    // ============ MULTIPLICAÇÃO ============
    @Test
    @DisplayName("Multiplicação de positivos")
    void multiplicacaoPositivos() {
        assertEquals(15, calc.multiplicar(5, 3));
    }

    @Test
    @DisplayName("Multiplicação de negativos")
    void multiplicacaoNegativos() {
        assertEquals(15, calc.multiplicar(-5, -3));
    }

    @Test
    @DisplayName("Multiplicação por zero")
    void multiplicacaoPorZero() {
        assertEquals(0, calc.multiplicar(5, 0));
    }

    // ============ DIVISÃO ============
    @Test
    @DisplayName("Divisão de positivos")
    void divisaoPositivos() {
        assertEquals(2, calc.dividir(10, 5));
    }

    @Test
    @DisplayName("Divisão de negativos")
    void divisaoNegativos() {
        assertEquals(-2, calc.dividir(-10, 5));
    }

    @Test
    @DisplayName("Divisão por zero deve lançar ArithmeticException")
    void divisaoPorZero() {
        ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> calc.dividir(10, 0)
        );
        assertEquals("Divisão por zero não é permitida.", ex.getMessage());
    }
}
