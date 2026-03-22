package game;

/*
CLASS: YourGameNameoids
DESCRIPTION: Extending Game, YourGameName is all in the paint method.
NOTE: This class is the metaphorical "main method" of your program,
      it is your control center.

*/

import camera.Camera;
import entity.Enemy;
import java.awt.*;

public class SuperTestudo extends Game {
	private Platform[] platforms;
	private Platform[] luckies;
	private Enemy[] enemies;

	private final int numberElements=10;
  	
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
  
  	@Override
	public void paint(Graphics brush) {
		brush.setColor(new Color(135, 206, 235));
		brush.fillRect(0, 0, width, height);

		// Draw world in world coordinates; camera offset applied so camera follows player at half screen
		Graphics2D g2 = (Graphics2D) brush;
		g2.translate(-camera.getX(), -camera.getY());

		drawCloud(brush, 100, 100);
		drawCloud(brush, 400, 50);
		drawCloud(brush, 750, 115);
		drawCloud(brush, 1100, 80);
		drawCloud(brush, 1500, 120);
		drawCloud(brush, 1725, 135);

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

	// helper method for drawing cute lil clouds in the sky
	private void drawCloud(Graphics brush, int x, int y) {
		brush.setColor(Color.WHITE);

		brush.fillOval(x, y, 40, 40);
		brush.fillOval(x + 20, y - 10, 45, 45);
		brush.fillOval(x + 40, y, 40, 40);
	}

	public Camera getCamera(){
		return camera;
	}
	public Platform[] getPlatforms() {
    	return platforms;
	}

	//returns the array of lucky blocks, which are used int he Player class to check for collisions
	public Platform[] getLuckyBlocks(){
		return luckies;
	}
	public Enemy[] getEnemies(){ 
		return enemies; 
	}
  
	public static void main (String[] args) {
   		SuperTestudo a = new SuperTestudo();
		a.repaint();
  }
}