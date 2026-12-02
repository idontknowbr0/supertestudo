# SuperTestudo

A custom 2D Java platformer inspired by classic side-scrollers, starring Testudo (the University of Maryland mascot) navigating platforms, dodging enemies, and collecting items. Built from scratch using core Java graphics and custom collision geometry.

## Features
- **Custom 2D Game Engine & Loop:** Built in pure Java without external game engines, featuring a dedicated game loop (`Game.java`, `SuperTestudo.java`) and responsive keyboard input handling (`KeyHandler.java`).
- **Custom Collision & Geometry System:** Implements `Polygon`, `Point`, and a `Collidable` interface for hitboxes, platform interactions, and entity boundaries.
- **Dynamic Side-Scrolling Camera:** Smooth viewport tracking (`Camera.java`) that follows player movement across levels.
- **Interactive Entities & Power-Ups:**
  - **Player (`Player.java`):** Multi-state sprite animations including idle, walking, jumping, and ducking across left/right orientations.
  - **Enemies (`Enemy.java`):** Autonomous enemy entities with distinct sprite rendering and collision logic.
  - **Lucky Blocks & Collectibles (`LuckyBlock.java`):** Interactive blocks spawning coins and fish items (`Coin`, `Fish`) with custom tile rendering.

## Project Structure
```text
SuperTestudo/
├── src/
│   ├── camera/
│   │   └── Camera.java         # Viewport tracking and coordinate offsets
│   ├── entity/
│   │   ├── Entity.java         # Base class for game characters
│   │   ├── Player.java         # Player physics, state machine, and sprite rendering
│   │   └── Enemy.java          # Enemy behavior and collision handling
│   └── game/
│       ├── SuperTestudo.java   # Main entry point and window initialization
│       ├── Game.java           # Core game loop, state updates, and rendering pipeline
│       ├── KeyHandler.java     # Real-time keyboard input listener
│       ├── Collidable.java     # Interface for hitbox and collision detection
│       ├── Polygon.java        # Custom 2D polygon geometry for hitboxes
│       ├── Point.java          # 2D coordinate representation
│       ├── Platform.java       # Solid terrain and platform tiles
│       └── LuckyBlock.java     # Interactive blocks, Coin, and Fish collectibles
└── res/
    ├── player/                 # Player directional and action sprites
    ├── enemy/                  # Enemy sprites
    └── tiles/                  # Environment tiles (brick, dirt, grass, lucky block, fish)
Getting Started
Prerequisites
Java Development Kit (JDK) 8 or higher

Running the Game
Clone the repository:

Bash
git clone [https://github.com/yourusername/supertestudo.git](https://github.com/yourusername/supertestudo.git)
cd supertestudo/SuperTestudo
Compile the source files:

Bash
javac -d bin src/camera/*.java src/entity/*.java src/game/*.java
Run the application (ensure res/ is on your classpath or working directory):

Bash
java -cp bin:res game.SuperTestudo
(On Windows, replace : with ; in -cp bin;res.)
