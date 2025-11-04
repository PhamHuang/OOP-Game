package Inputs;

import Entities.Paddle;
import Main.Board;
import Main.GameStates;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    Board board;

    public KeyHandler(Board board) {
        this.board = board;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch(board.gameState) {
            case MAINMENU:
                if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
                    board.ui.hoverIndex--;
                    board.playSE(0);
                    if (board.ui.hoverIndex < 0) {
                        board.ui.hoverIndex = 3;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
                    board.ui.hoverIndex++;
                    board.playSE(0);
                    if (board.ui.hoverIndex > 3) {
                        board.ui.hoverIndex = 0;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    switch(board.ui.hoverIndex) {
                        case 0:
                            board.resetGame();
                            break;
                        case 1:
                            board.gameState = GameStates.SETTINGS;
                            board.stopMusic();
                            break;
                        case 2:
                            board.gameState = GameStates.GUIDE;
                            board.stopMusic();
                            break;
                        case 3:
                            System.exit(0);
                            break;
                    }
                    board.playSE(0);
                    board.ui.hoverIndex = 0;
                }
                break;
            case SETTINGS:
                if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
                    board.ui.hoverIndex--;
                    board.playSE(0);
                    if (board.ui.hoverIndex < 0) {
                        board.ui.hoverIndex = 2;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
                    board.ui.hoverIndex++;
                    board.playSE(0);
                    if (board.ui.hoverIndex > 2) {
                        board.ui.hoverIndex = 0;
                    }
                }

                if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
                    if (board.ui.hoverIndex == 0 && board.music.volumeScale > 0) {
                        board.music.volumeScale--;
                        board.music.checkVolume();
                        board.playSE(0);
                    }
                    if (board.ui.hoverIndex == 1 && board.soundE.volumeScale > 0) {
                        board.soundE.volumeScale--;
                        board.playSE(0);
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    if (board.ui.hoverIndex == 0 && board.music.volumeScale < 5) {
                        board.music.volumeScale++;
                        board.music.checkVolume();
                        board.playSE(0);
                    }
                    if (board.ui.hoverIndex == 1 && board.soundE.volumeScale < 5) {
                        board.soundE.volumeScale++;
                        board.playSE(0);
                    }
                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (board.ui.hoverIndex == 2) {
                        board.gameState = GameStates.MAINMENU;
                        board.ui.hoverIndex = 0;
                        board.playMusic(1);
                    }
                }
                break;
            case PLAYING:
                if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
                    Paddle.moveLeft = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    Paddle.moveRight = true;
                }
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    board.gameState = GameStates.PAUSEMENU;
                }
                break;
            case PAUSEMENU:
                if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
                    board.ui.hoverIndex--;
                    board.playSE(0);
                    if (board.ui.hoverIndex < 0) {
                        board.ui.hoverIndex = 3;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
                    board.ui.hoverIndex++;
                    board.playSE(0);
                    if (board.ui.hoverIndex > 3) {
                        board.ui.hoverIndex = 0;
                    }
                }

                if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
                    if (board.ui.hoverIndex == 0 && board.music.volumeScale > 0) {
                        board.music.volumeScale--;
                        board.music.checkVolume();
                        board.playSE(0);
                    }
                    if (board.ui.hoverIndex == 1 && board.soundE.volumeScale > 0) {
                        board.soundE.volumeScale--;
                        board.playSE(0);
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    if (board.ui.hoverIndex == 0 && board.music.volumeScale < 5) {
                        board.music.volumeScale++;
                        board.music.checkVolume();
                        board.playSE(0);
                    }
                    if (board.ui.hoverIndex == 1 && board.soundE.volumeScale < 5) {
                        board.soundE.volumeScale++;
                        board.playSE(0);
                    }
                }

                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (board.ui.hoverIndex == 2) {
                        board.stopMusic();
                        board.gameState = GameStates.MAINMENU;
                        board.ui.hoverIndex = 0;
                        board.playMusic(1);
                    }
                    if (board.ui.hoverIndex == 3) {
                        board.gameState = GameStates.PLAYING;
                        board.ui.hoverIndex = 0;
                    }
                }

                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    board.gameState = GameStates.PLAYING;
                }
                break;
            case GAMEOVER:
                if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
                    board.ui.hoverIndex--;
                    board.playSE(0);
                    if (board.ui.hoverIndex < 0) {
                        board.ui.hoverIndex = 1;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
                    board.ui.hoverIndex++;
                    board.playSE(0);
                    if (board.ui.hoverIndex > 1) {
                        board.ui.hoverIndex = 0;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    switch(board.ui.hoverIndex) {
                        case 0:
                            board.resetGame();
                            break;
                        case 1:
                            board.gameState = GameStates.MAINMENU;
                            board.stopMusic();
                            board.playMusic(1);
                            break;
                    }
                    board.playSE(0);
                    board.ui.hoverIndex = 0;
                }
                break;

            case WINNING:
                if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
                    board.ui.hoverIndex--;
                    board.playSE(0);
                    if (board.ui.hoverIndex < 0) {
                        board.ui.hoverIndex = 1;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
                    board.ui.hoverIndex++;
                    board.playSE(0);
                    if (board.ui.hoverIndex > 1) {
                        board.ui.hoverIndex = 0;
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    switch(board.ui.hoverIndex) {
                        case 0:
                            board.resetGame();
                            break;
                        case 1:
                            board.gameState = GameStates.MAINMENU;
                            board.stopMusic();
                            board.playMusic(1);
                            break;
                    }
                    board.playSE(0);
                    board.ui.hoverIndex = 0;
                }
                break;

            case GUIDE:
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    board.gameState = GameStates.MAINMENU;
                    board.playMusic(1);
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (board.gameState) {
            case PLAYING:
                if(e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
                    Paddle.moveLeft = false;
                } 
                if(e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    Paddle.moveRight = false;
                }
                break;
        }
    }
}
