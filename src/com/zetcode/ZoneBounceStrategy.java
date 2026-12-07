package com.zetcode;

// Strategy - Concrete Strategy (the original rule of the game)
// The paddle is split into 5 zones. The part of the paddle the ball hits decides
// the new direction, so the player can aim the ball.
// This code was moved here from Board.checkCollision() without changes.
public class ZoneBounceStrategy implements BounceStrategy {

    @Override
    public void bounce(Ball ball, Paddle paddle) {

        int paddleLPos = (int) paddle.getRect().getMinX();
        int ballLPos = (int) ball.getRect().getMinX();

        int first = paddleLPos + 8;
        int second = paddleLPos + 16;
        int third = paddleLPos + 24;
        int fourth = paddleLPos + 32;

        if (ballLPos < first) {

            ball.setXDir(-1);
            ball.setYDir(-1);
        }

        if (ballLPos >= first && ballLPos < second) {

            ball.setXDir(-1);
            ball.setYDir(-1 * ball.getYDir());
        }

        if (ballLPos >= second && ballLPos < third) {

            ball.setXDir(0);
            ball.setYDir(-1);
        }

        if (ballLPos >= third && ballLPos < fourth) {

            ball.setXDir(1);
            ball.setYDir(-1 * ball.getYDir());
        }

        if (ballLPos > fourth) {

            ball.setXDir(1);
            ball.setYDir(-1);
        }
    }
}
