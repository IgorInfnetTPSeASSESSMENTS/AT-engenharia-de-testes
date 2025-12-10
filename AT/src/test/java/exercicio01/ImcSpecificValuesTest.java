package exercicio01;

import net.jqwik.api.*;
import net.jqwik.api.constraints.DoubleRange;

import static org.assertj.core.api.Assertions.*;

class ImcSpecificValuesTest {

    @Property
    void testIMCIntervaloPlausivel(
            @ForAll @DoubleRange(min = 40, max = 200) double peso,
            @ForAll @DoubleRange(min = 1.40, max = 2.20) double altura
    ) {
        double imc = CalculoIMC.calcularPeso(peso, altura);

        // Cálculo dos limites reais possíveis dado o intervalo do @DoubleRange:
        //
        // * Limite mínimo:
        //   Usamos o menor peso (40 kg) e a maior altura (2.20 m).
        //   Isso gera o IMC mínimo possível dentro do domínio testado:
        //   40 / (2.20²) ≈ 8.26.
        //
        // * Limite máximo:
        //   Usamos o maior peso (200 kg) e a menor altura (1.40 m).
        //   Isso gera o IMC máximo possível dentro do domínio testado:
        //   200 / (1.40²) ≈ 102.04.
        //
        // Esses limites foram escolhidos porque:
        // - Correspondem aos valores extremos possíveis dentro dos ranges fornecidos ao Jqwik.
        // - Garantem que qualquer contraexemplo gerado esteja realmente fora do esperado.
        // - Evitam falsos positivos, já que o teste só falha quando o cálculo realmente extrapola
        //   a combinação física possível dada pelo próprio domínio do teste.

        double minImc = 40.0 / (2.20 * 2.20);
        double maxImc = 200.0 / (1.40 * 1.40);

        assertThat(imc)
                .as("IMC deve estar dentro dos limites reais possíveis dado o range de peso e altura")
                .isGreaterThanOrEqualTo(minImc)
                .isLessThanOrEqualTo(maxImc);
    }

    // -------------------------------
    // TESTES DE VALORES ESPECÍFICOS
    // -------------------------------

    // Explicação geral para os três exemplos:
    //
    // Esses valores foram escolhidos porque representam situações comuns no cálculo de IMC,
    // cobrindo diferentes faixas de peso e altura, garantindo que:
    // - o método funciona para combinações típicas do dia a dia,
    // - não há comportamento inesperado em valores médios,
    // - o cálculo permanece dentro de limites plausíveis para seres humanos.

    @Example
    void testExemplo1() {
        // 80 kg e 1.80 m representam um adulto de peso médio.
        // IMC ≈ 24.69 — dentro de uma faixa fisiológica totalmente normal.
        double imc = CalculoIMC.calcularPeso(80, 1.80);
        assertThat(imc)
                .isGreaterThanOrEqualTo(10.0)
                .isLessThanOrEqualTo(60.0);
    }

    @Example
    void testExemplo2() {
        // 60 kg e 1.60 m representam um adulto leve com altura mais baixa.
        // IMC ≈ 23.43 — outro valor realista e comum no cotidiano.
        double imc = CalculoIMC.calcularPeso(60, 1.60);
        assertThat(imc)
                .isGreaterThanOrEqualTo(10.0)
                .isLessThanOrEqualTo(60.0);
    }

    @Example
    void testExemplo3() {
        // 100 kg e 1.75 m representam um caso de IMC elevado, mas ainda plausível.
        // IMC ≈ 32.65 — dentro do limite superior fisiológico escolhido (60).
        // O valor foi escolhido para garantir que o método também lida bem com faixas altas.
        double imc = CalculoIMC.calcularPeso(100, 1.75);
        assertThat(imc)
                .isGreaterThanOrEqualTo(10.0)
                .isLessThanOrEqualTo(60.0);
    }
}
