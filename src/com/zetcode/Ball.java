package com.zetcode;

import java.awt.Point;
import java.awt.Rectangle;

// Strategy - Context: the ball does not know how to bounce off the paddle,
// it asks its BounceStrategy
public class Ball extends Sprite {

    private int xdir;
    private int ydir;
    // how the ball bounces off the paddle (the classic rule is the default)
    private BounceStrategy bounceStrategy = new ZoneBounceStrategy();

    public Ball() {

        initBall();
    }

    private void initBall() {
        
        xdir = 1;
        ydir = -1;

        loadImage("src/resources/ball.png");
        resetState();
    }

    void move() {

        x += xdir;
        y += ydir;

        if (x == 0) {

            setXDir(1);
        }

        if (x == Commons.WIDTH - getImageWidth()) {

            System.out.println(getImageWidth());
            setXDir(-1);
        }

        if (y == 0) {

            setYDir(1);
        }
    }

    private void resetState() {

        x = Commons.INIT_BALL_X;
        y = Commons.INIT_BALL_Y;
    }

    void setXDir(int x) {

        xdir = x;
    }

    void setYDir(int y) {

        ydir = y;
    }

    int getYDir() {

        return ydir;
    }

    // the player can change how the ball bounces off the paddle
    void setBounceStrategy(BounceStrategy bounceStrategy) {

        this.bounceStrategy = bounceStrategy;
    }

    // the ball touched the paddle, so the strategy decides the new direction
    void bounceOffPaddle(Paddle paddle) {

        bounceStrategy.bounce(this, paddle);
    }

    // bounce the ball off a brick, depending on which side it touched
    // (moved here from Board.checkCollision)
    void bounceOff(Rectangle target) {

        int ballLeft = (int) getRect().getMinX();
        int ballHeight = (int) getRect().getHeight();
        int ballWidth = (int) getRect().getWidth();
        int ballTop = (int) getRect().getMinY();

        var pointRight = new Point(ballLeft + ballWidth + 1, ballTop);
        var pointLeft = new Point(ballLeft - 1, ballTop);
        var pointTop = new Point(ballLeft, ballTop - 1);
        var pointBottom = new Point(ballLeft, ballTop + ballHeight + 1);

        if (target.contains(pointRight)) {

            setXDir(-1);
        } else if (target.contains(pointLeft)) {

            setXDir(1);
        }

        if (target.contains(pointTop)) {

            setYDir(1);
        } else if (target.contains(pointBottom)) {

            setYDir(-1);
        }
    }
}
