package regexpassword;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class RegexValidationTest {

    private RegexValidation validate;

    @BeforeEach
    void setUp() {
        this.validate = new RegexValidation();
    }

    @ParameterizedTest
    @MethodSource("dataPassword")
    void test_should_return_expected_for_password_verification(String password, boolean expected) {
        boolean result = validate.isValidPassword(password);
        assertThat(result).isEqualTo(expected);
    }

    static Stream<Arguments> dataPassword() {
        return Stream.of(
                Arguments.of(null, false),
                Arguments.of("", false),
                Arguments.of("Password1", true),
                Arguments.of("Password1!", false),
                Arguments.of("password", false),
                Arguments.of("PASSWORD", false),
                Arguments.of("Pass1", false),
                Arguments.of("Pass0rd", true),
                Arguments.of("Pass0rd!", false),
                Arguments.of("Password_", false),
                Arguments.of("JeRaconteMaVie12", true)
        );
    }
}
