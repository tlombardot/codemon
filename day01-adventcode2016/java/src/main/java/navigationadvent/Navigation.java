package navigationadvent;

import java.util.HashSet;
import java.util.Set;

public class Navigation {

    private int x;
    private int y;

    private Direction currentDirection = Direction.NORTH;
    private final Set<Position> position = new HashSet<>();
    private Position firstTwice;

    public String[] instructions(String input) {
        if (input.isBlank()) return new String[0];
        return input.trim().split(",\\s*");
    }


    public int[] deplacement(String[] instructions) {
        position.add(new Position(x, y));
        for (String instruction : instructions) {
            turn(instruction.charAt(0));
            int steps = getInt(instruction);
            avancerCase(steps);
        }
        return new int[]{x, y};
    }

    private void avancerCase(int steps) {
        for (int i = 0; i < steps; i++) {
            x += currentDirection.getDirectionX();
            y += currentDirection.getDirectionY();
            Position currentPosition = new Position(x, y);
            if (!position.add(currentPosition) && firstTwice == null) {
                firstTwice = currentPosition;
            }
        }
    }

    private static int getInt(String instruction) {
        return Integer.parseInt(instruction.substring(1));
    }

    private void turn(char turn) {
        if (turn == 'L') {
            this.currentDirection = Direction.values()[(this.currentDirection.ordinal() + 3) % 4];
        } else {
            this.currentDirection = Direction.values()[(this.currentDirection.ordinal() + 1) % 4];
        }
    }


    public int distance() {
        return Math.abs(x) + Math.abs(y);
    }

    public int firstLocationTwice(){
        return firstTwice == null ? -1 : Math.abs(firstTwice.x()) + Math.abs(firstTwice.y());
    }


}
