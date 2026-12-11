package trace;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

public class ChristmasPathTest {

    private static final String COORDINATE1 = "146,9100993.735213475,4644628.741834837";
    private static final String COORDINATE2 = "183,7714456.11274088,5639226.707649254";
    private static final Point POINT2 = new Point(183, 7714456.11274088, 5639226.707649254);
    private static final Point POINT1 = new Point(146, 9100993.735213475, 4644628.741834837);
    private ChristmasPath trace;

    @BeforeEach
    void setUp() {
        this.trace = new ChristmasPath();
    }

    @Test
    void test_should_read_trace(){
        assertThat(this.trace.readTrace(COORDINATE1+ "\n" +
                COORDINATE2))
                .containsExactly(
                        COORDINATE1,
                        COORDINATE2
                );
    }

    @Test
    void test_should_convert_trace_to_point(){
        assertThat(this.trace.convertToPoint(new String[]{COORDINATE2,
                COORDINATE1})).containsExactly(
                POINT2,
                POINT1
        );
    }

    @Test
    void test_should_sort_trace_by_ascending_order(){
        this.trace.convertToPoint(new String[]{COORDINATE2,
                COORDINATE1});
        assertThat(this.trace.sortTrace()).containsExactly(
                POINT1,
                POINT2
        );
    }

    @Test
    void test_should_convert_to_wgs84(){
        Point result = this.trace.convertToWGS84(POINT2);
        assertThat(result.x()).isCloseTo(69.30, within(0.01));
        assertThat(result.y()).isCloseTo(45.11, within(0.01));
    }

    @Test
    void test_should_calculate_distance_between_first_points_and_last_points(){
        this.trace.convertToPoint(new String[]{COORDINATE2,
                COORDINATE1});
        this.trace.sortTrace();
        assertThat(this.trace.calculateDistance()).isCloseTo(1267.94, within(0.01));    }

}
