package navigation;

public class Building {
    private static final String ELF = "🧝";
    private static final char UP_SIGNAL = '(';
    private static final char DOWN_SIGNAL = ')';
    private static final int UP_NORMAL = 1;
    private static final int UP_ELF = -2;
    private static final int DOWN_NORMAL = -1;
    private static final int DOWN_ELF = 3;

    public static int whichFloor(String signalStream) {
        boolean hasElf = signalStream.contains(ELF);
        int upFloor = hasElf ? UP_ELF : UP_NORMAL;
        int downFloor = hasElf ? DOWN_ELF : DOWN_NORMAL;

        return signalStream.chars()
                .map(signal -> stepFor(signal, upFloor, downFloor))
                .sum();

    }
    
    private static int stepFor(int signal, int upFloor, int downFloor) {
        if (signal == UP_SIGNAL) {
            return upFloor;
        } else if (signal == DOWN_SIGNAL) {
            return downFloor;
        }
        return 0;
    }
}
