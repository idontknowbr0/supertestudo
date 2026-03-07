package game;

/*
CLASS: YourGameNameoids
DESCRIPTION: Extending Game, YourGameName is all in the paint method.
NOTE: This class is the metaphorical "main method" of your program,
      it is your control center.

*/
import java.awt.*;

public class SuperTestudo extends Game {
	static int counter = 0;
  public SuperTestudo() {
    super("SuperTestudo!",800,600);
    this.setFocusable(true);
	this.requestFocus();
  }
  
	public void paint(Graphics brush) {
    	brush.setColor(Color.black);
    	brush.fillRect(0,0,width,height);

		player.paint(brush);
  }
  
	public static void main (String[] args) {
   		SuperTestudo a = new SuperTestudo();
		a.repaint();
  }
}