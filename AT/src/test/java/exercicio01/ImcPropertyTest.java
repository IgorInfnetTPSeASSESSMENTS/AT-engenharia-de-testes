package exercicio01;

import net.jqwik.api.*;
import net.jqwik.api.constraints.DoubleRange;
import org.junit.jupiter.api.Assertions;

public class ImcPropertyTest {

    @Property
    @Label("IMC deve ser sempre positivo para peso e altura válidos.")
    void imcNuncaDeveSerNegativo(
            @ForAll @DoubleRange(min = 0.1, max = 300.0) double peso,
            @ForAll @DoubleRange(min = 0.1, max = 2.5) double altura
    ) {
        double imc = CalculoIMC.calcularPeso(peso, altura);

        Assertions.assertTrue(imc > 0,
                "IMC inválido: deveria ser sempre positivo para peso e altura válidos.");
    }
}

