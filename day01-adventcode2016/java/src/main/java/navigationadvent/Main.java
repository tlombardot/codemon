package navigationadvent;

import java.io.IOException;
import java.util.Objects;

public class Main {

    static void main() throws IOException {
        Navigation navigation = new Navigation();
        String[] instructions;
        try (var is = Main.class.getResourceAsStream("/input.txt")) {
            String input = new String(Objects.requireNonNull(is).readAllBytes());
            instructions = navigation.instructions(input);
        }
        int[] deplacement = navigation.deplacement(instructions);
        int distance = navigation.distance();
        int firstLocationTwice = navigation.firstLocationTwice();
        System.out.println("Deplacement: (" + deplacement[0] + ", " + deplacement[1] + ")");
        System.out.println("Distance: " + distance);
        System.out.println("First location visited twice: " + firstLocationTwice);
    }
}
