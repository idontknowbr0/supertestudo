package game;

/*
CLASS: SuperTestudo
DESCRIPTION: Extending Game, SuperTestudo is all in the paint method.
NOTE: This class is the metaphorical "main method" of your program,
      it is your control center.

*/

import camera.Camera;
import entity.Enemy;
import java.awt.*;
import java.util.Arrays;
import java.util.function.Consumer;

/**
 * The main game class for SuperTestudo. Extends Game to provide the
 * concrete game world: platforms, lucky blocks, enemies, the player,
 * and background scenery. Acts as the entry point for the application.
 * 
 * @author Aanchal Puri, Sophia Cheng
 */
public class SuperTestudo extends Game {
	private Platform[] platforms;
	private Platform[] luckies;
	private Enemy[] enemies;

	private final int numberElements=10;
  	
	/**
     * Constructs the SuperTestudo game. Initializes the window, creates
     * all lucky blocks, platforms, and enemies and places them in the world.
     */
	public SuperTestudo() {
		super("SuperTestudo!",800,600);
		this.setFocusable(true);
		this.requestFocus();
		LuckyBlock lb1= new LuckyBlock(265, 75);
		LuckyBlock lb2= new LuckyBlock(800, 270);
		LuckyBlock lb3= new LuckyBlock(1300, 175);
		LuckyBlock lb4= new LuckyBlock(1675, 270);
		luckies = new Platform[numberElements];
		luckies[0]=lb1;
		luckies[1]=lb2;
		luckies[2]=lb3;
		luckies[3]=lb4;

		//platforms are the green rectangles that the player can jump on (at different heights)
		platforms = new Platform[] {
			new Platform(200, 190, 200, 18, new Color(34, 139, 34)),
            new Platform(320, 325, 150, 18, new Color(34, 139, 34)),
            new Platform(540, 270, 150, 18, new Color(34, 139, 34)),
			new Platform(710, 165, 150, 18, new Color(34, 139, 34)),
			new Platform(950, 225, 150, 18, new Color(34, 139, 34)),
			new Platform(1250, 300, 150, 18, new Color(34, 139, 34)),
			new Platform(1550, 225, 150, 18, new Color(34, 139, 34)),
        };

		enemies = new Enemy[] {
		new Enemy(platforms[0]),  
		new Enemy(platforms[2]), 
		new Enemy(platforms[4]),  
		new Enemy(platforms[6]),
		};
	}
  
	/**
     * Paints the full game world each frame. Draws the sky background,
     * translates the graphics context by the camera offset, then renders
     * clouds, ground, platforms, lucky blocks, enemies, and the player
     * in back-to-front order.
     *
     * @param brush the Graphics context to paint with
     */
  	@Override
	public void paint(Graphics brush) {
		brush.setColor(new Color(135, 206, 235));
		brush.fillRect(0, 0, width, height);

		// Draw world in world coordinates; camera offset applied so camera follows player at half screen
		Graphics2D g2 = (Graphics2D) brush;
		g2.translate(-camera.getX(), -camera.getY());

		/**
		 * Using lambda to draw clouds from an array of coordinates, functional 
		 * interface is the built-in Consumer interface
		*/
		int[][] clouds = {{100,100},{400,50},{750,115},{1100,80},{1500,120},{1725,135}};
		Consumer<int[]> drawC = (c) -> {
			drawCloud(brush, c[0], c[1]);
		};
		Arrays.stream(clouds).forEach(drawC);

		Color brown = new Color(139, 69, 19);
		Platform dirt = new Platform(-500, getGameHeight() - 190, 3000, 200, brown);
		dirt.paint(brush);
		Platform ground = new Platform(-500, getGameHeight() - 193, 3000, 10, Color.GREEN);
		ground.paint(brush);

		for (Platform p : platforms) {
            p.paint(brush);
        }
		
		for (Platform p : luckies) {
			if (p != null) p.paint(brush);
		}

		for (Enemy e : enemies) {
    		e.paint(brush);
		}

		player.paint(brush);
	}

	/**
     * Draws a simple three-oval cloud shape at the given position.
     *
     * @param brush the Graphics context to paint with
     * @param x     the left x coordinate of the cloud
     * @param y     the top y coordinate of the cloud
     */
	private void drawCloud(Graphics brush, int x, int y) {
		brush.setColor(Color.WHITE);

		brush.fillOval(x, y, 40, 40);
		brush.fillOval(x + 20, y - 10, 45, 45);
		brush.fillOval(x + 40, y, 40, 40);
	}

	/**
     * Returns the camera used to track the player across the world.
     *
     * @return the game's Camera instance
     */
	public Camera getCamera(){
		return camera;
	}

	/**
     * Returns the array of platforms the player can stand on. 
	 * Used in other classes
     *
     * @return the platforms array
     */
	public Platform[] getPlatforms() {
    	return platforms;
	}

	/**
     * Returns the array of lucky blocks the player can interact with.
     *
     * @return the lucky blocks array
     */
	public Platform[] getLuckyBlocks(){
		return luckies;
	}

	/**
     * Returns the array of enemies currently in the world.
     *
     * @return the enemies array
     */
	public Enemy[] getEnemies(){ 
		return enemies; 
	}
  
	/**
     * Creates and starts the game.
     *
     * @param args command line argument stuff
     */
	public static void main (String[] args) {
   		SuperTestudo a = new SuperTestudo();
		a.repaint();
  }
}