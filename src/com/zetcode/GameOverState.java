package com.zetcode;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

// State - Concrete State: the end screen. It shows "Game Over" or "Victory"
// (both behave the same, only the message is different).
public class GameOverState implements GameState {

    private final Board board;
    private final String message;

    public GameOverState(Board board, String message) {

        this.board = board;
        this.message = message;
    }

    @Override
    public void draw(Graphics2D g2d) {

        g2d.setColor(Color.BLACK);
        board.drawCentered(g2d, message, new Font("Verdana", Font.BOLD, 18), Commons.WIDTH / 2);
        board.drawCentered(g2d, "Press ENTER for the menu", new Font("Verdana", Font.PLAIN, 12),
                Commons.WIDTH / 2 + 35);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        // Enter goes back to the menu
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {

            board.setState(new MenuState(board));
        }
    }
}
