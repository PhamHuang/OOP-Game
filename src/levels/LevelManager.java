package levels;

import Entities.Brick;
import Main.Board;
import Main.GameStates;

public class LevelManager {
    private final Board board;
    private final Level[] levels;
    private int currentLevelIndex = 0;

    private final int maxLevel;

    public LevelManager(Board board) {
        this.board = board;
        this.levels = new Level[3];

        // Khởi tạo 3 level
        levels[0] = new Level(new int[][]{
                {0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 2, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, -2, 0, 0}
        });

        levels[1] = new Level(new int[][]{
                {0, 0, 0, 2, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 1, 0, 1, 0}
        });

        levels[2] = new Level(new int[][]{
                {0, 0, 2, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0}
        });

        this.maxLevel = levels.length;
    }

    public void loadCurrentLevel() {
        board.bricks.clear();
        board.brickCount = 0;

        Level level = levels[currentLevelIndex];
        int brickWidth = 45;
        int brickHeight = 20;

        for (int row = 0; row < level.getRows(); row++) {
            for (int col = 0; col < level.getCols(); col++) {
                int value = level.getBrickValue(row, col);
                if (value != 0) {
                    int x = col * brickWidth;
                    int y = row * brickHeight + 60;
                    Brick brick = new Brick(x, y, brickWidth, brickHeight, value);
                    board.bricks.add(brick);
                    if (value > 0) {
                        board.brickCount++;
                    }
                }
            }
        }

        // Reset ball & paddle
        board.ball.setDefaultValue();
        board.paddle.setDefaultValue();
    }

    public void nextLevel() {
        currentLevelIndex++;
        if (currentLevelIndex >= maxLevel) {
            board.gameState = GameStates.MAINMENU; // hoặc WINNING nếu có
        } else {
            loadCurrentLevel();
        }
    }

    public void reset() {
        currentLevelIndex = 0;
        loadCurrentLevel();
    }

    public int getCurrentLevel() {
        return currentLevelIndex + 1;
    }

    public int getMaxLevel() {
        return maxLevel;
    }

    public boolean isLastLevel() {
        return currentLevelIndex >= maxLevel - 1;
    }
}