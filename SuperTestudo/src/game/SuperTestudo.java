package game;

/*
CLASS: YourGameNameoids
DESCRIPTION: Extending Game, YourGameName is all in the paint method.
NOTE: This class is the metaphorical "main method" of your program,
      it is your control center.

*/

import camera.Camera;
import java.awt.*;

public class SuperTestudo extends Game {
	static int counter = 0;
	private Platform[] elements;
	private final int numberElements=10;
  public SuperTestudo() {
    super("SuperTestudo!",800,600);
    this.setFocusable(true);
	this.requestFocus();
	LuckyBlock lb1= new LuckyBlock(50, 270);
	LuckyBlock lb2= new LuckyBlock(700, 270);
	elements = new Platform[numberElements];
	elements[0]=lb1;
	elements[1]=lb2;
  }
  
  
	public void paint(Graphics brush) {
		brush.setColor(new Color(135, 206, 235));
		brush.fillRect(0, 0, width, height);

		// Draw world in world coordinates; camera offset applied so camera follows player at half screen
		Graphics2D g2 = (Graphics2D) brush;
		g2.translate(-camera.getX(), -camera.getY());

		Color brown = new Color(139, 69, 19);
		Platform dirt = new Platform(-500, getGameHeight() - 190, 2000, 200, brown);
		dirt.paint(brush);
		Platform ground = new Platform(-500, getGameHeight() - 193, 2000, 10, Color.GREEN);
		ground.paint(brush);
		for (Platform p : elements) {
			if (p != null) p.paint(brush);
		}

		player.paint(brush);
	}
	public Camera getCamera(){
		return camera;
	}
  
	public static void main (String[] args) {
   		SuperTestudo a = new SuperTestudo();
		a.repaint();
  }
}