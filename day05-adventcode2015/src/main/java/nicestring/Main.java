package nicestring;


import java.io.IOException;
import java.util.Objects;

public class Main {

    void main() throws IOException {
        NiceCheckString niceCheckString = new NiceCheckString();
        String[] strings;
        try(var vars = getClass().getResourceAsStream("/input.txt")) {
            strings = new String(Objects.requireNonNull(vars).readAllBytes()).split("\n");
        }
        System.out.println("Count of nice strings: " + niceCheckString.countNiceStrings(strings));
        System.out.println("Count of nice strings part two: " + niceCheckString.countNiceStringsPartTwo(strings));
    }
}
