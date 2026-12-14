package nicestring;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class NiceCheckStringTest {

    private NiceCheckString niceCheckString;

    @BeforeEach
    void setUp() {
        this.niceCheckString = new NiceCheckString();
    }

    @Test
    void should_return_true_for_nice_string() {
        assertThat(niceCheckString.isNice("ugknbfddgicrmopn")).isTrue();
    }

    @Test
    void should_return_false_for_naughty_string() {
        assertThat(niceCheckString.isNice("jchzalrnumimnmhp")).isFalse();
    }

    @Test
    void should_return_count_files_of_nice_strings() {
        String[] strings = {"ugknbfddgicrmopn", "jchzalrnumimnmhp", "haegwjzuvuyypxyu", "dvszwmarrgswjxmb"};
        assertThat(niceCheckString.countNiceStrings(strings)).isEqualTo(1);
    }

    @Test
    void should_return_count_files_of_nice_strings_part_two() {
        String[] strings = {"qjhvhtzxzqqjkmpb", "xxyxx", "uurcxstgmygtbstg", "ieodomkazucvgmuy"};
        assertThat(niceCheckString.countNiceStringsPartTwo(strings)).isEqualTo(2);
    }

}
