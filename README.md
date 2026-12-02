# SuperTestudo

A custom 2D Java platformer inspired by classic side-scrollers, starring Testudo (the University of Maryland mascot) navigating platforms, dodging enemies, and collecting items. Built from scratch in Java using object-oriented principles and custom 2D collision geometry. Featured video detailing how it works: https://youtu.be/1yCCUG0-YJ0

## Features
- **Custom 2D Game Engine & Loop:** Built in pure Java without external game engines, featuring a dedicated game loop (`Game.java`, `SuperTestudo.java`) and responsive keyboard input handling (`KeyHandler.java`).
- **Custom Collision & Geometry System:** Implements `Polygon`, `Point`, and a `Collidable` interface for hitboxes, platform interactions, and entity boundaries.
- **Dynamic Side-Scrolling Camera:** Smooth viewport tracking (`Camera.java`) that follows player movement across levels.
- **Interactive Entities & Collectibles:**
  - **Player (`Player.java`):** Multi-state sprite animations including idle, walking, jumping, and ducking across left/right orientations.
  - **Enemies (`Enemy.java`):** Autonomous enemy entities with distinct sprite rendering and collision logic.
  - **Lucky Blocks & Items (`LuckyBlock.java`):** Interactive blocks spawning coins and fish items (`Coin`, `Fish`) with custom tile rendering.

## Controls
- **Move Left / Right:** Arrow Keys / `A` & `D`
- **Jump:** Up Arrow / `W` / `Space`
- **Duck:** Down Arrow / `S`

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
```

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Running from the Command Line
1. Clone the repository:
   ```bash
   git clone [https://github.com/yourusername/supertestudo.git](https://github.com/yourusername/supertestudo.git)
   cd supertestudo/SuperTestudo
   ```
2. Compile the source files:
   ```bash
   javac -d bin src/camera/*.java src/entity/*.java src/game/*.java
   ```
3. Run the application:
   - **macOS / Linux:**
     ```bash
     java -cp bin:res game.SuperTestudo
     ```
   - **Windows:**
     ```bash
     java -cp bin;res game.SuperTestudo
     ```

### Running in an IDE (Eclipse / VS Code)
1. Open or import the `SuperTestudo` folder as a Java project.
2. Ensure `src` is marked as the Source Folder and `res` is included on the build classpath.
3. Run `game.SuperTestudo` as a Java Application.

## Technologies Used
- **Language:** Java (Java AWT / Swing for windowing and 2D graphics rendering)
- **Concepts:** Object-Oriented Programming (Inheritance, Interfaces, Polymorphism), Custom 2D Polygon Collision Detection, Game Loop Architecture, Sprite Animation
````[cite: 1]
