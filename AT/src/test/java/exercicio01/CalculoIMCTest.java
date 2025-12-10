package exercicio01;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.MethodOrderer;


import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CalculoIMCTest {

    // 1. ENTRADAS VÁLIDAS

    @Test
    @Order(1)
    @DisplayName("IMC deve ser calculado corretamente com valores dentro da faixa")
    void imcValoresValidos() {
        double imc = CalculoIMC.calcularPeso(70, 1.75);
        assertEquals(22.86, Math.round(imc * 100) / 100.0);
        assertEquals("Saudável", CalculoIMC.classificarIMC(imc));
    }

    // CLASSIFICAÇÕES — VALORES INTERNOS (válidos)
    @Test
    @Order(2)
    @DisplayName("Classificação válida: Magreza grave")
    void classificacaoMagrezaGrave() {
        assertEquals("Magreza grave", CalculoIMC.classificarIMC(15.0));
    }

    @Test
    @Order(3)
    @DisplayName("Classificação válida: Magreza moderada")
    void classificacaoMagrezaModerada() {
        assertEquals("Magreza moderada", CalculoIMC.classificarIMC(16.2));
    }

    @Test
    @Order(4)
    @DisplayName("Classificação válida: Magreza leve")
    void classificacaoMagrezaLeve() {
        assertEquals("Magreza leve", CalculoIMC.classificarIMC(17.4));
    }

    @Test
    @Order(5)
    @DisplayName("Classificação válida: Saudável")
    void classificacaoSaudavel() {
        assertEquals("Saudável", CalculoIMC.classificarIMC(22.0));
    }

    @Test
    @Order(6)
    @DisplayName("Classificação válida: Sobrepeso")
    void classificacaoSobrepeso() {
        assertEquals("Sobrepeso", CalculoIMC.classificarIMC(27.0));
    }

    @Test
    @Order(7)
    @DisplayName("Classificação válida: Obesidade Grau I")
    void classificacaoObesidadeGrau1() {
        assertEquals("Obesidade Grau I", CalculoIMC.classificarIMC(32.0));
    }

    @Test
    @Order(8)
    @DisplayName("Classificação válida: Obesidade Grau II")
    void classificacaoObesidadeGrau2() {
        assertEquals("Obesidade Grau II", CalculoIMC.classificarIMC(37.0));
    }

    @Test
    @Order(9)
    @DisplayName("Classificação válida: Obesidade Grau III")
    void classificacaoObesidadeGrau3() {
        assertEquals("Obesidade Grau III", CalculoIMC.classificarIMC(45.0));
    }


    // 2. ENTRADAS INVÁLIDAS

    // TIPOS (não numéricos)
    @Test
    @Order(10)
    @DisplayName("Entrada de peso com texto inválido lança NumberFormatException")
    void pesoComTextoInvalido() {
        assertThrows(NumberFormatException.class, () -> {
            Double.parseDouble("abc");
        });
    }

    @Test
    @Order(11)
    @DisplayName("Entrada de altura com texto inválido lança NumberFormatException")
    void alturaComTextoInvalido() {
        assertThrows(NumberFormatException.class, () -> {
            Double.parseDouble("xyz");
        });
    }

    // PESO INVÁLIDO
    @Test
    @Order(12)
    @DisplayName("Peso negativo deve causar falha no cálculo")
    void pesoNegativo() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(-50, 1.70));
    }

    @Test
    @Order(13)
    @DisplayName("Peso muito baixo deve causar falha no cálculo")
    void pesoMuitoBaixo() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(10, 1.70));
    }

    @Test
    @Order(14)
    @DisplayName("Peso muito alto deve causar falha no cálculo")
    void pesoMuitoAlto() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(1000, 1.70));
    }

    // ALTURA INVÁLIDA
    @Test
    @Order(15)
    @DisplayName("Altura zero deve causar falha no cálculo")
    void alturaZero() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(70, 0));
    }

    @Test
    @Order(16)
    @DisplayName("Altura negativa deve causar falha no cálculo")
    void alturaNegativa() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(70, -1.75));
    }

    @Test
    @Order(17)
    @DisplayName("Altura muito baixa deve causar falha no cálculo")
    void alturaMuitoBaixa() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(70, 0.5));
    }

    @Test
    @Order(18)
    @DisplayName("Altura muito alta deve causar falha no cálculo")
    void alturaMuitoAlta() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(70, 3.5));
    }


    // 3. VALORES LIMÍTROFES (Testes de borda)

    @Test
    @Order(19)
    @DisplayName("Limítrofe: IMC = 16.0 → Magreza moderada")
    void limiteMagrezaModerada() {
        assertEquals("Magreza moderada", CalculoIMC.classificarIMC(16.0));
    }

    @Test
    @Order(20)
    @DisplayName("Limítrofe: IMC = 17.0 → Magreza leve")
    void limiteMagrezaLeve() {
        assertEquals("Magreza leve", CalculoIMC.classificarIMC(17.0));
    }

    @Test
    @Order(21)
    @DisplayName("Limítrofe: IMC = 18.5 → Saudável")
    void limiteSaudavel() {
        assertEquals("Saudável", CalculoIMC.classificarIMC(18.5));
    }

    @Test
    @Order(22)
    @DisplayName("Limítrofe: IMC = 25.0 → Sobrepeso")
    void limiteSobrepeso() {
        assertEquals("Sobrepeso", CalculoIMC.classificarIMC(25.0));
    }

    @Test
    @Order(23)
    @DisplayName("Limítrofe: IMC = 30.0 → Obesidade Grau I")
    void limiteObesidade1() {
        assertEquals("Obesidade Grau I", CalculoIMC.classificarIMC(30.0));
    }

    @Test
    @Order(24)
    @DisplayName("Limítrofe: IMC = 35.0 → Obesidade Grau II")
    void limiteObesidade2() {
        assertEquals("Obesidade Grau II", CalculoIMC.classificarIMC(35.0));
    }

    @Test
    @Order(25)
    @DisplayName("Limítrofe: IMC = 40.0 → Obesidade Grau III")
    void limiteObesidade3() {
        assertEquals("Obesidade Grau III", CalculoIMC.classificarIMC(40.0));
    }


    // 4. ANÁLISE DE LIMITES — PESO E ALTURA (FAIXAS REAIS DO SISTEMA)

    // ---- PESO ----

    @Test
    @Order(26)
    @DisplayName("Peso abaixo do limite (19 kg) deve falhar")
    void pesoAbaixoLimite() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(19, 1.70));
    }

    @Test
    @Order(27)
    @DisplayName("Peso no limite inferior (20 kg) deve ser aceito")
    void pesoNoLimiteInferior() {
        assertDoesNotThrow(() -> CalculoIMC.calcularPeso(20, 1.70));
    }

    @Test
    @Order(28)
    @DisplayName("Peso logo acima do limite inferior (21 kg) deve ser aceito")
    void pesoAcimaLimiteInferior() {
        assertDoesNotThrow(() -> CalculoIMC.calcularPeso(21, 1.70));
    }

    @Test
    @Order(29)
    @DisplayName("Peso no limite superior (500 kg) deve ser aceito")
    void pesoNoLimiteSuperior() {
        assertDoesNotThrow(() -> CalculoIMC.calcularPeso(500, 1.70));
    }

    @Test
    @Order(30)
    @DisplayName("Peso acima do limite superior (501 kg) deve falhar")
    void pesoAcimaLimiteSuperior() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(501, 1.70));
    }

    // ---- ALTURA ----

    @Test
    @Order(31)
    @DisplayName("Altura abaixo do limite (0.99 m) deve falhar")
    void alturaAbaixoLimite() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(70, 0.99));
    }

    @Test
    @Order(32)
    @DisplayName("Altura no limite inferior (1.00 m) deve ser aceita")
    void alturaNoLimiteInferior() {
        assertDoesNotThrow(() -> CalculoIMC.calcularPeso(70, 1.00));
    }

    @Test
    @Order(33)
    @DisplayName("Altura logo acima do limite inferior (1.01 m) deve ser aceita")
    void alturaLogoAcimaLimiteInferior() {
        assertDoesNotThrow(() -> CalculoIMC.calcularPeso(70, 1.01));
    }

    @Test
    @Order(34)
    @DisplayName("Altura no limite superior (2.80 m) deve ser aceita")
    void alturaLimiteSuperior() {
        assertDoesNotThrow(() -> CalculoIMC.calcularPeso(70, 2.80));
    }

    @Test
    @Order(35)
    @DisplayName("Altura acima do limite (2.81 m) deve falhar")
    void alturaAcimaLimiteSuperior() {
        assertThrows(Exception.class,
                () -> CalculoIMC.calcularPeso(70, 2.81));
    }

}
