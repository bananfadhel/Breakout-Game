package com.zetcode;

// Strategy - Strategy interface
// One way for the ball to bounce off the paddle. Ball only knows this interface,
// so the rebound rule can be changed without changing Ball or the game loop.
public interface BounceStrategy {

    // change the direction of the ball after it touched the paddle
    void bounce(Ball ball, Paddle paddle);
}
