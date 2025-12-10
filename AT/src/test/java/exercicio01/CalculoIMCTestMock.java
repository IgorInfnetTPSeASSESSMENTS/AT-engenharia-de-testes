package exercicio01;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

public class CalculoIMCTestMock {

    @Test
    void testCalcularPesoComMock() {
        try (MockedStatic<CalculoIMC> mock = mockStatic(CalculoIMC.class)) {

            mock.when(() -> CalculoIMC.calcularPeso(80.0, 1.80))
                    .thenReturn(24.69);

            double imc = CalculoIMC.calcularPeso(80.0, 1.80);

            assertThat(imc).isEqualTo(24.69);
        }
    }
}

