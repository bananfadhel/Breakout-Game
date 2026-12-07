# Breakout Game – CCSW 413 Design Patterns Project

This is our group project for **CCSW 413 Software Design Patterns** at the University of Jeddah.
We took an open-source Java Breakout game and we're refactoring it using design patterns, two from each category (Creational, Structural, Behavioral), one stage at a time.

Original game by Jan Bodnar: https://github.com/janbodnar/Java-Breakout-Game (BSD 2-Clause License)

![Breakout game screenshot](breakout_game.png)

## Team
- Banan Fadhel
- Enas Alqarni
- Dana Alshahrani
- Jana Akkad
- Joury Ghorab

## Progress
- [x] Stage 1 – Creational: Factory Method + Builder
- [x] Stage 2 – Structural: Composite + Flyweight
- [x] Stage 3 – Behavioral: State + Strategy

## Stage 3 – What we did

### State (the game screens)
Before, `Board` used the flags `inMenu` and `inGame` and had if / else chains in `paintComponent()` and in the key handler to decide what to draw and which keys to accept.
Now every screen is a class that implements `GameState`: `MenuState`, `PlayingState` and `GameOverState`.
`Board` (the context) only keeps the current `state` and calls `state.draw(...)`, `state.update()` and `state.keyPressed(...)`.
Each state decides the next one, for example `PlayingState` → `GameOverState` when the ball is lost.

### Strategy (the paddle rebound)
Before, the 5-zone rebound rule was written inside `Board.checkCollision()`.
Now `Ball` keeps a `BounceStrategy` and calls `bounceStrategy.bounce(ball, paddle)`.
- `ZoneBounceStrategy` → the original 5-zone rule (Classic level, same behaviour as before)
- `ReflectBounceStrategy` → the paddle is a mirror, the ball always goes up (Hard level)

`MenuState` chooses the strategy together with the level builder. To get the old Hard level back, use `ZoneBounceStrategy` for key 2 in `MenuState`.

## Stage 2 – What we did

### Composite (the brick wall)
Before, `Board` kept a `Brick[]` and had separate loops to draw the bricks, check the ball against each brick and test for victory.
Now the wall is a tree: `BrickGroup` (wall) → `BrickGroup` (rows) → `Brick` (leaves). `Brick` and `BrickGroup` both implement `BrickComponent`, so `Board` just calls
`wall.draw(...)`, `wall.checkCollision(ball)` and `wall.isDestroyed()`. The level builders now build rows of bricks and put them in the wall.

### Flyweight (shared pictures)
Before, every `Sprite` created its own `ImageIcon` and kept its own image, width and height fields, so the 30 bricks made 30 separate load requests for only two different files, and nothing in our design shared them.
Now `SpriteImageFactory` loads each picture once and shares it as a `SpriteImage` (intrinsic state: image and size).
Each sprite keeps only its own position (extrinsic state) and passes it to `SpriteImage.draw(g, x, y, observer)`.

## Stage 1 – What we did

### Factory Method (creating bricks)
Before, `Board` created every brick directly with `new Brick(x, y)`.
Now bricks are created through `BrickFactory`, and `ClassicBrickFactory` decides which brick to make:
- `'N'` → normal `Brick` (breaks in 1 hit)
- `'S'` → `StrongBrick` (needs 2 hits, cracks after the first one)

### Builder (building levels)
Before, the whole level was hard-coded inside `Board.gameInit()`.
Now we followed the Robot example from the lecture:
- `Level` is the product (bricks + speed)
- `LevelBuilder` is the builder interface
- `ClassicLevelBuilder` and `HardLevelBuilder` build two different levels
- `LevelEngineer` is the director that calls the building steps
- `Board` just asks for the finished level

The two patterns work together: each builder gets a `BrickFactory` and uses it to create the bricks.

When the game starts, a menu lets the player pick the level: press **1** for Classic or **2** for Hard. Board then passes the chosen builder to `LevelEngineer`. After Game Over or Victory, press **Enter** to go back to the menu.

## How to run
Run these from the project folder:
```bash
javac -d out src/com/zetcode/*.java
java -cp out com.zetcode.Breakout
```
Pick a level with **1** or **2**, then use the left and right arrow keys to move the paddle.
