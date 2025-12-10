package exercicio01;

import net.jqwik.api.Arbitraries;
import net.jqwik.api.Arbitrary;
import net.jqwik.api.Provide;

class CustomGenerators {

    @Provide
    Arbitrary<Double> alturasExtremas() {
        return Arbitraries.of(0.1, 0.5, 3.0, 5.0);
    }

    @Provide
    Arbitrary<Double> pesosExtremos() {
        return Arbitraries.of(1.0, 30.0, 350.0, 500.0);
    }
}

