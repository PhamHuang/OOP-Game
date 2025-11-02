package levels;

import java.util.ArrayList;

public class Level {
    private final int[][] brickLayout;

    public Level(int[][] brickLayout) {
        this.brickLayout = brickLayout;
    }

    public int getBrickValue(int row, int col) {
        if (row < 0 || row >= brickLayout.length || col < 0 || col >= brickLayout[0].length) {
            return 0;
        }
        return brickLayout[row][col];
    }

    public int getRows() {
        return brickLayout.length;
    }

    public int getCols() {
        return brickLayout[0].length;
    }
}
