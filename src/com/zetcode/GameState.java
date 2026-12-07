package com.zetcode;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

// State - State interface
// Every screen of the game (menu, playing, game over) is a state. The Board
// sends drawing, key presses and game ticks to the current state.
public interface GameState {

    // called once when the Board changes to this state
    default void enter() { }

    // draw the screen of this state
    void draw(Graphics2D g2d);

    // one step of the game loop (only the playing state uses it)
    default void update() { }

    default void keyPressed(KeyEvent e) { }

    default void keyReleased(KeyEvent e) { }
}
