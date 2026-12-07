package com.zetcode;

// Strategy - Concrete Strategy (used by the Hard level)
// The paddle works like a mirror: the ball always goes up and keeps its sideways
// direction, so it does not matter where it hits the paddle and the player
// cannot aim it.
public class ReflectBounceStrategy implements BounceStrategy {

    @Override
    public void bounce(Ball ball, Paddle paddle) {

        ball.setYDir(-1);
    }
}
