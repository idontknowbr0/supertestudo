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

abstract class Game extends Canvas {
  protected boolean on = true;
  protected int width, height;
  protected Image buffer;
  
  //anonymous class for key handling, so that we can set the booleans to true/false when keys are pressed/released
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

  public int getGameHeight() { return height; }
  public int getGameWidth() { return width; }

  // 'paint' will be called every tenth of a second that the game is on.
	@Override
  abstract public void paint(Graphics brush);
  
  // 'update' paints to a buffer then to the screen, then waits a tenth of
  // a second before repeating itself, assuming the game is on. This is done
  // to avoid a choppy painting experience if repainted in pieces.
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
  
  // 'sleep' is a simple helper function used in 'update'.
  private void sleep(int time) {
    try {Thread.sleep(time);} catch(Exception exc){};
  }
}