package game;

/*
CLASS: Game
DESCRIPTION: A painted canvas in its own window, updated every tenth second.
USAGE: Extended by YourGameName.
NOTE: You don't need to understand the details here, no fiddling neccessary.*/
import camera.Camera;
import entity.Enemy;
import entity.Player;
import java.awt.*;
import java.awt.event.*;


/**
 * Abstract base class for the SuperTestudo game.
 * Sets up the game window, input handling, buffered rendering stuff,
 * and the main game loop. Extended by SuperTestudo, which provides
 * the concrete paint method and game-specific state.
 * 
 * @author Aanchal Puri
 * @author Sophia Cheng
 */
abstract class Game extends Canvas {
  protected boolean on = true;
  protected int width, height;
  protected Image buffer;
  
    /**
     * Anonymous KeyHandler that sets input booleans when keys are
     * pressed or released. Supports W/A/S/D and arrow keys.
     */  
    KeyHandler keyH = new KeyHandler(){
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
            upPressed = true;
            upJustPressed = true;
        }
        if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
            downPressed = true;
        }
        if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
            leftPressed = true;
            leftJustPressed = true;
        }
        if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP)  upPressed = false;
        if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) downPressed = false;
        if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) leftPressed = false;
        if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) rightPressed = false;
    }
  };

  protected Camera camera = new Camera(0, 0);
  Player player = new Player((SuperTestudo)this, keyH);


  /**
   * Constructs the game window with the given title and dimensions.
   * Registers the key listener, creates the frame, and initializes
   * the off-screen buffer for double-buffered rendering.
   *
   * @param name     the title shown in the window's title bar
   * @param inWidth  the width of the game window in pixels
   * @param inHeight the height of the game window in pixels
   */
	public Game(String name, int inWidth, int inHeight) {
	  width = inWidth;
	  height = inHeight;
	  this.addKeyListener(keyH);
    this.setFocusable(true);
	  // Frame can be read as 'window' here.
    Frame frame = new Frame(name);
    frame.add(this);
    frame.setSize(width,height);
    frame.setVisible(true);
    frame.setResizable(false);
    frame.addWindowListener(new WindowAdapter() { 
      @Override
      public void windowClosing(WindowEvent e) {
        System.exit(0);
      } 
    });
    
    buffer = createImage(width, height);
	}

  /**
   * Returns the height of the game window.
   *
   * @return game height in pixels
   */
  public int getGameHeight() { return height; }

  /**
   * Returns the width of the game window.
   *
   * @return game width in pixels
   */
  public int getGameWidth() { return width; }

  /**
   * Abstract paint method implemented by the subclass to draw
   * all game elements each frame.
   *
   * @param brush the Graphics context to draw with
   */
	@Override
  abstract public void paint(Graphics brush);
  
  /**
   * The main game loop. Updates the player and all enemies, resets
   * advances the camera, then paints to the off-screen buffer and 
   * flips it to the screen. Sleeps 10ms between frames and sets when 
   * the next repaint should occur.
   *
   * @param brush the Graphics context provided
   */
  @Override
  public void update(Graphics brush) {
    
    Platform[] platforms = ((SuperTestudo)this).getPlatforms();
    Platform[] luckyBlocks = ((SuperTestudo)this).getLuckyBlocks();
    
    player.update(brush, platforms, luckyBlocks);

    Enemy[] enemies = ((SuperTestudo)this).getEnemies();
    if (enemies != null) {
      for (Enemy e : enemies) {
        if (e.isAlive()) e.update(player);
      }
    }
    
    keyH.upJustPressed = false;
    camera.update(player, width, height);
    
    paint(buffer.getGraphics());
    brush.drawImage(buffer,0,0,this);
    if (on) {sleep(10); repaint();}
  }
  
  /**
   * Pauses the game loop for the given number of milliseconds.
   *
   * @param time the number of milliseconds to sleep
   */  
  private void sleep(int time) {
    try {Thread.sleep(time);

    } catch(Exception exc){
        System.out.println("SLEEP ERROR");
    }
  }
}