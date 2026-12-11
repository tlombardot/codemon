package navigationadvent;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class NavigationTest {

    private Navigation navigation;

    @BeforeEach
    void setUp() {
        this.navigation = new Navigation();
    }

    @Test
    void test_instructions(){
        assertThat(this.navigation.instructions("R2, L3"))
                .isEqualTo(new String[]{"R2","L3"});

    }

    @Test
    void test_deplacement(){
        assertThat(this.navigation.deplacement(new String[]{"R2", "L3"})).isEqualTo(new int[]{2,3});
    }


    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "R2, L3         | 5",
            "R2, R2, R2     | 2",
            "R5, L5, R5, R3 | 12"
    })
    void test_distance_parametrized(String instructions, int expectedDistance){
        this.navigation.deplacement(this.navigation.instructions(instructions));
        assertThat(this.navigation.distance()).isEqualTo(expectedDistance);
    }

    @Test
    void test_firstLocationTwice() {
        this.navigation.deplacement(this.navigation.instructions("R8, R4, R4, R8"));
        assertThat(this.navigation.firstLocationTwice()).isEqualTo(4);
    }

}
