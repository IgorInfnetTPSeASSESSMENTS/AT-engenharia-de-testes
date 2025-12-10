package exercicio01;

import net.jqwik.api.*;
import org.junit.jupiter.api.Assertions;

public class ImcExtremityTest {

    @Property
    @Label("IMC deve ser finito mesmo com alturas e pesos extremos")
    void imcComValoresExtremos(
            @ForAll("pesosExtremos") double peso,
            @ForAll("alturasExtremas") double altura
    ) {
        double imc = CalculoIMC.calcularPeso(peso, altura);

        Assertions.assertTrue(
                Double.isFinite(imc),
                "IMC inválido gerado: " + imc
        );
    }

    @Provide
    Arbitrary<Double> alturasExtremas() {
        return new CustomGenerators().alturasExtremas();
    }

    @Provide
    Arbitrary<Double> pesosExtremos() {
        return new CustomGenerators().pesosExtremos();
    }
}