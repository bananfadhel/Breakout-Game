package com.zetcode;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// State - Context: the Board keeps the current GameState and sends everything
// (drawing, keys, game ticks) to it. The game flow is no longer written in Board.
public class Board extends JPanel {

    private Timer timer;
    // the current screen of the game: menu, playing or game over
    private GameState state;

    public Board() {

        initBoard();
    }

    private void initBoard() {

        addKeyListener(new TAdapter());
        setFocusable(true);
        setPreferredSize(new Dimension(Commons.WIDTH, Commons.HEIGHT));

        // the game starts on the menu
        setState(new MenuState(this));
    }

    // change the state of the game (the states call this to move to the next one)
    void setState(GameState state) {

        this.state = state;
        state.enter();
        repaint();
    }

    // the playing state starts the game loop
    void startTimer(int period) {

        timer = new Timer(period, new GameCycle());
        timer.start();
    }

    void stopTimer() {

        timer.stop();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        var g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);

        state.draw(g2d);

        Toolkit.getDefaultToolkit().sync();
    }

    // writes a line of text in the middle of the screen (used by the states)
    void drawCentered(Graphics2D g2d, String text, Font font, int y) {

        FontMetrics fontMetrics = this.getFontMetrics(font);
        g2d.setFont(font);
        g2d.drawString(text, (Commons.WIDTH - fontMetrics.stringWidth(text)) / 2, y);
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyReleased(KeyEvent e) {

            state.keyReleased(e);
        }

        @Override
        public void keyPressed(KeyEvent e) {

            state.keyPressed(e);
        }
    }

    private class GameCycle implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            doGameCycle();
        }
    }

    private void doGameCycle() {

        state.update();
        repaint();
    }
}
