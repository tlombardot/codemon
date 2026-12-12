package gift;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.function.Function;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class GiftSelectorTest {
    @Test
    void select_first_feasible_gift_for_nice_child() {
        assertEquals("Toy",
                evaluateRequestFor(child ->
                        child.nice()
                                .requestingFeasibleGift("Toy")
                                .requestingFeasibleGift("Book")
                ));
    }

    @Test
    void return_nothing_for_nice_child_with_only_infeasible_gifts() {
        assertNull(evaluateRequestFor(child ->
                child.nice()
                        .requestingInfeasibleGift("Toy")
                        .requestingInfeasibleGift("Book")
        ));
    }

    @Test
    void select_last_feasible_gift_for_normal_child() {
        assertEquals("Book", evaluateRequestFor(child ->
                child.normal()
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("PS5")
                        .requestingFeasibleGift("Book")
        ));
    }

    @Test
    void returns_nothing_for_normal_child_with_only_infeasible_gifts() {
        assertNull(evaluateRequestFor(child ->
                child.normal()
                        .requestingInfeasibleGift("Toy")
                        .requestingInfeasibleGift("Book")
        ));
    }

    @Test
    void returns_nothing_for_naughty_child_regardless_of_gifts() {
        assertNull(evaluateRequestFor(child ->
                child.naughty()
                        .requestingFeasibleGift("Toy")
        ));
    }

    @ParameterizedTest
    @MethodSource("child_normal_with_14_years_old_or_older")
    void return_expected_for_child_normal_with_14_years_old_or_older(double kindness, String expectedGift) {
        assertEquals(expectedGift, evaluateRequestFor(child ->
                child.normal()
                        .withAge(14)
                        .withKindness(kindness)
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("Book")
        ));
    }

    static Stream<Arguments> child_normal_with_14_years_old_or_older() {
        return Stream.of(
                Arguments.of(0.4, null),
                Arguments.of(0.5, null),
                Arguments.of(0.6, "Book")
        );
    }

    @ParameterizedTest
    @MethodSource("child_nice_with_14_years_old_or_older")
    void return_expected_for_child_nice_with_14_years_old_or_older(double kindness, String expectedGift) {
        assertEquals(expectedGift, evaluateRequestFor(child ->
                child.nice()
                        .withAge(14)
                        .withKindness(kindness)
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("Book")
        ));
    }

    static Stream<Arguments> child_nice_with_14_years_old_or_older() {
        return Stream.of(
                Arguments.of(0.4, null),
                Arguments.of(0.5, null),
                Arguments.of(0.6, "Toy")
        );
    }

    @Test
    void return_nothing_for_child_naughty_with_14_years_old_or_older() {
        assertNull(evaluateRequestFor(child ->
                child.naughty()
                        .withAge(14)
                        .withKindness(0.6)
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("Book")
        ));
    }



    private String evaluateRequestFor(Function<ChildBuilder, ChildBuilder> childConfiguration) {
        return GiftSelector.selectGiftFor(
                childConfiguration.apply(ChildBuilder.aChild()).build()
        );
    }
}