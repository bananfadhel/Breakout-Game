package com.zetcode;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

// State - Concrete State: the start screen where the player picks the level
public class MenuState implements GameState {

    private final Board board;

    public MenuState(Board board) {

        this.board = board;
    }

    @Override
    public void draw(Graphics2D g2d) {

        g2d.setColor(Color.BLACK);
        board.drawCentered(g2d, "BREAKOUT", new Font("Verdana", Font.BOLD, 26), 130);
        board.drawCentered(g2d, "Choose a level", new Font("Verdana", Font.PLAIN, 14), 185);
        board.drawCentered(g2d, "1  -  Classic", new Font("Verdana", Font.BOLD, 16), 225);
        board.drawCentered(g2d, "2  -  Hard", new Font("Verdana", Font.BOLD, 16), 255);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        // 1 = classic level, 2 = hard level (the Hard level also uses the mirror rebound)
        if (key == KeyEvent.VK_1 || key == KeyEvent.VK_NUMPAD1) {

            board.setState(new PlayingState(board,
                    new ClassicLevelBuilder(new ClassicBrickFactory()),
                    new ZoneBounceStrategy()));
        } else if (key == KeyEvent.VK_2 || key == KeyEvent.VK_NUMPAD2) {

            board.setState(new PlayingState(board,
                    new HardLevelBuilder(new ClassicBrickFactory()),
                    new ReflectBounceStrategy()));
        }
    }
}
