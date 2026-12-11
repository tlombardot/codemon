package trace;

import java.io.IOException;
import java.util.Objects;

public class Main {

    static void main() throws IOException {
        ChristmasPath trace = new ChristmasPath();
        String path;
        try (var is = Main.class.getResourceAsStream("/trace.txt")) {
            path = new String(Objects.requireNonNull(is).readAllBytes());
        }
        trace.convertToPoint(trace.readTrace(path));
        trace.sortTrace();
        System.out.println("Distance entre le premier et le dernier point: \n" + trace.calculateDistance() + " km");

    }
}
