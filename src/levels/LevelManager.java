package levels;

import Entities.Brick;
import Main.Board;
import Main.GameStates;

public class LevelManager {
    private final Board board;
    private final Level[] levels;
    private int currentLevelIndex = 0;

    private final int maxLevel;

    private int lastLoadedLevel = -1;

    public LevelManager(Board board) {
        this.board = board;
        this.levels = new Level[3];

        levels[0] = new Level(new int[][]{
                {1, 1, 1, 1, 1, 1, 0, 1},
                {0, 0, 0, -2, 0, -2, 0, 0},
                {2, 2, 2, 2, 2, 2, 2, 2},
                {-2, 0, -2, -2, 0, 0, 0, -2},
                {3, 3, 3, 3, 0, 0, 0, 0}
        });
        levels[1] = new Level(new int[][]{
                {0, 1, 1, 1, 1, 1, 1, 0},
                {1, -2, 2, 2, 2, 2, -2, 1},
                {1, 2, 3, 3, 3, 3, 2, 1},
                {1, -2, 2, 2, 2, 2, -2, 1},
                {0, 1, 1, 1, 1, 1, 1, 0},
        });
        levels[2] = new Level(new int[][]{
                {2, 2, 2, 2, 2, 1, 2, 2},
                {0, 0, 1, 1, -2, 0, 1, 2},
                {3, 3, 3, 3, -2, 0, -2, 3},
                {2, 2, 2, 2, -2, 0, -2, 1},
                {1, 1, 1, 1, -2, 0, -2, 1},
                {-2, -2, -2, -2, -2, 0, -2, -2}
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
                    Brick brick = new Brick(x, y, brickWidth, brickHeight, value, board);
                    board.bricks.add(brick);
                    if (value > 0) {
                        board.brickCount++;
                    }
                }
            }
        }

        int current = currentLevelIndex + 1;
        if (current != lastLoadedLevel) {
            board.ui.showLevelPopup();
            lastLoadedLevel = current;
        }

        // Reset ball & paddle
        board.ball.setDefaultValue();
        board.paddle.setDefaultValue();
    }

    public int getCurrentLevelNumber() {
        return currentLevelIndex + 1;
    }

    // Sửa method nextLevel() để gọi popup
    public void nextLevel() {
        currentLevelIndex++;
        if (currentLevelIndex >= maxLevel) {
            board.gameState = GameStates.WINNING;
        } else {
            board.balls.clear();
            board.powerUps.clear();
            board.createBall();
            board.resetPaddleSize(); // Reset paddle
            loadCurrentLevel();
        }
    }

    public void reset() {
        currentLevelIndex = 0;
        lastLoadedLevel = -1; // Reset để hiện popup Level 1
        loadCurrentLevel();   // Sẽ hiện popup Level 1
    }

    public boolean isLastLevel() {
        return currentLevelIndex >= maxLevel - 1;
    }
}