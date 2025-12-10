package exercicio01;

import net.jqwik.api.*;
import org.assertj.core.api.Assertions;


public class ImcCounterExampleTest {

    @Property
    @Label("IMC nunca deve ser negativo — teste sem restrições")
    void testIMCComValoresAleatorios(
            @ForAll double peso,
            @ForAll double altura
    ) {
        double imc = CalculoIMC.calcularPeso(peso, altura);
        Assertions.assertThat(imc).isGreaterThanOrEqualTo(0);
    }
}
