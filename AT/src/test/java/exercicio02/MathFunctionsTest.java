package exercicio02;

import net.jqwik.api.*;
import net.jqwik.api.constraints.*;
import org.junit.jupiter.api.Assertions;

import java.util.Arrays;

public class MathFunctionsTest {

    // Criamos um MathLogger fake para os testes
    private final MathLogger fakeLogger = (operation, inputs) -> { /* não faz nada */ };

    // Instância da classe refatorada
    private final MathFunctions math = new MathFunctions(fakeLogger);

    // a) MultiplyByTwo -> resultado sempre par
    @Property
    void multiplyByTwoAlwaysEven(@ForAll int number) {
        int result = math.multiplyByTwo(number);
        Assertions.assertTrue(result % 2 == 0);
    }

    // b) GenerateMultiplicationTable -> todos os elementos são múltiplos do número original
    @Property
    void tableElementsAreMultiples(
            @ForAll("nonZeroInts") int number,
            @ForAll @IntRange(min = 1, max = 50) int limit
    ) {
        int[] table = math.generateMultiplicationTable(number, limit);
        for (int i = 0; i < limit; i++) {
            Assertions.assertEquals(0, table[i] % number);
        }
    }

    @Provide
    Arbitrary<Integer> nonZeroInts() {
        return Arbitraries.integers()
                .between(-1000, 1000)
                .filter(n -> n != 0);
    }

    // c) IsPrime -> para qualquer primo, nenhum divisor além de 1 e dele mesmo
    @Property
    void primeHasNoDivisors(@ForAll("primeNumbers") int prime) {
        Assertions.assertTrue(math.isPrime(prime));
        for (int i = 2; i < prime; i++) {
            Assertions.assertNotEquals(0, prime % i);
        }
    }

    @Provide
    Arbitrary<Integer> primeNumbers() {
        return Arbitraries.integers()
                .between(2, 5000)
                .filter(n -> math.isPrime(n));
    }

    // d) CalculateAverage -> valor sempre entre o menor e maior elemento
    @Property
    void averageWithinBounds(@ForAll("intArrays") int[] array) {
        double avg = math.calculateAverage(array);
        int min = Arrays.stream(array).min().getAsInt();
        int max = Arrays.stream(array).max().getAsInt();

        Assertions.assertTrue(avg >= min && avg <= max);
    }

    @Provide
    Arbitrary<int[]> intArrays() {
        return Arbitraries.integers()
                .between(-10000, 10000)
                .array(int[].class)
                .ofMinSize(1)
                .ofMaxSize(200);
    }
}
