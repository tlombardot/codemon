package navigation;

public class Building {
    private static final String ELF = "🧝";

    public static int whichFloor(String signalStream) {
        boolean hasElf = signalStream.contains(ELF);
        int floor = 0;

        for (int i = 0; i < signalStream.length(); i++) {
            char c = signalStream.charAt(i);
            if (c == '(') {
                floor += hasElf ? -2 : 1;
            } else if (c == ')') {
                floor += hasElf ? 3 : -1;
            }
        }

        return floor;
    }
}
