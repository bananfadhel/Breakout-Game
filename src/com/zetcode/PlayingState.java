package com.zetcode;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

// State - Concrete State: the game is running
// It owns the objects of one game (ball, paddle, wall) and runs the game loop.
// Builder: the level is built by LevelEngineer with the LevelBuilder from the menu.
// Strategy: the BounceStrategy from the menu is given to the ball.
public class PlayingState implements GameState {

    private final Board board;
    private final Ball ball;
    private final Paddle paddle;
    // Composite: the whole wall is one component
    private final BrickComponent wall;
    private final int speed;

    public PlayingState(Board board, LevelBuilder builder, BounceStrategy bounceStrategy) {

        this.board = board;

        ball = new Ball();
        ball.setBounceStrategy(bounceStrategy);
        paddle = new Paddle();

        LevelEngineer engineer = new LevelEngineer(builder);
        engineer.makeLevel();
        Level level = engineer.getLevel();

        wall = level.getWall();
        speed = level.getSpeed();
    }

    // the game starts: start the timer of the game loop
    @Override
    public void enter() {

        board.startTimer(speed);
    }

    @Override
    public void draw(Graphics2D g2d) {

        // Flyweight: each sprite draws the shared picture at its own x, y.
        // Composite: one call draws the whole wall.
        ball.draw(g2d, board);
        paddle.draw(g2d, board);
        wall.draw(g2d, board);
    }

    @Override
    public void update() {

        ball.move();
        paddle.move();
        checkCollision();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        paddle.keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {

        paddle.keyReleased(e);
    }

    // the game is over, so we stop the timer and show the end screen
    private void finish(String message) {

        board.stopTimer();
        board.setState(new GameOverState(board, message));
    }

    private void checkCollision() {

        if (ball.getRect().getMaxY() > Commons.BOTTOM_EDGE) {

            finish("Game Over");
            return;
        }

        // Composite: one call asks all the rows and bricks if they are destroyed.
        if (wall.isDestroyed()) {

            finish("Victory");
            return;
        }

        // Strategy: the ball decides how to bounce with its BounceStrategy
        if ((ball.getRect()).intersects(paddle.getRect())) {

            ball.bounceOffPaddle(paddle);
        }

        // Composite: one call checks the ball against every brick.
        wall.checkCollision(ball);
    }
}
