package game;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class LuckyBlock extends Platform{
    //makes u immune for 10 seconds, needs to be able to collide,
    private static final int PLATFORM_WIDTH=35;
    private static final int PLATFORM_HEIGHT=35;
    private boolean isHit = false;
    private Coin coin;

    public LuckyBlock(int x, int y){
        super(x, y, PLATFORM_WIDTH, PLATFORM_HEIGHT, Color.YELLOW);
    }

    // Call this when Testudo bumps his head on the lucky block.
    public void hit() {
        if (!isHit) {
            this.rotation = 45; // Rotate 45 degrees
            this.isHit = true;

            coin = new Coin((int)position.x + PLATFORM_WIDTH / 2, (int)position.y);
        }
    }

    public void update() {
        if (coin != null) {
            coin.update();
        }
    }

    //private inner class requirement, only exists in the lucky block class and handles the coin logic and animations
    private class Coin{
        double x, y;
        double velY = -8.0;
        double gravity = 0.5;
        int size = 12;

        private Coin(int x, int y) {
            this.x = x;
            this.y = y;
        }

        void update() {
            //coin goes up and then falls down
            velY += gravity;
            y += velY;
            
            //stops the coin from going down forever, disppears after a little distance
            if (y > position.y + 100) {
                coin = null; 
            }
        }

        void paint(Graphics brush) {
            brush.setColor(new Color(255, 215, 0)); // Gold color
            brush.fillOval((int)x - size/2, (int)y - size/2, size, size);
            brush.setColor(Color.BLACK);
            brush.drawOval((int)x - size/2, (int)y - size/2, size, size);
        }
    }

    @Override
    public void paint(Graphics brush) {
        super.paint(brush);
        brush.setColor(Color.BLACK);
        
        int centerX = (int) (position.x + PLATFORM_WIDTH / 2);
        int centerY = (int) (position.y + PLATFORM_HEIGHT / 2);
        
        if(!isHit) {
            Font prev = brush.getFont();
            Font qFont = new Font(Font.SANS_SERIF, Font.BOLD, 24);
            brush.setFont(qFont);
            
            Graphics2D g2 = (Graphics2D) brush;
            int w = g2.getFontMetrics(qFont).stringWidth("?");
            int h = g2.getFontMetrics(qFont).getAscent();
            brush.drawString("?", centerX - w / 2, centerY + h / 2);
            brush.setFont(prev);
        }

        //draws the coin
        if (coin != null) {
                coin.paint(brush);
        }
    }
}
