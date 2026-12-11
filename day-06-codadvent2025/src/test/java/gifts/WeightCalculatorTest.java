package gifts;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;


import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class WeightCalculatorTest {

    static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(new int[]{2, 5, 7, 10,}, 6.0),
                Arguments.of(new int[]{2}, 2.0),
                Arguments.of(new int[]{}, 0.00),
                Arguments.of(new int[]{1, 2}, 1.50)
        );
    }

    @ParameterizedTest
    @MethodSource("testData")
    void test_averageWeight(int[] weights, double expected) {
        assertThat(WeightCalculator.averageWeight(weights)).isEqualTo(expected);
    }
}
