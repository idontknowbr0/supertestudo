package game;
import entity.Player;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/**
 * A special platform block that the player can activate by jumping into
 * it from below. When hit, it rotates 45 degrees and spawns either a coin
 * or a fish power-up that floats upward and can be collected by the player.
 * 
 * @author Sophia Cheng (the lucky blocks, fish inner class & different powerups) 
 * @author Aanchal Puri (collision logic, coin inner class & animation)
 */
public class LuckyBlock extends Platform {
    private static final int PLATFORM_WIDTH=35;
    private static final int PLATFORM_HEIGHT=35;
    private boolean isHit = false;
    private Coin coin;

    /**
     * Constructs a LuckyBlock at the given world position.
     *
     * @param x the x coordinate of the block's left edge
     * @param y the y coordinate of the block's top edge
     */
    public LuckyBlock(int x, int y){
        super(x, y, PLATFORM_WIDTH, PLATFORM_HEIGHT, Color.YELLOW);
    }

    /**
     * Activates the lucky block when the player bumps it from below.
     * Rotates the block 45 degrees and randomly spawns either a Fish
     * power-up or a standard Coin. Has no effect if already hit.
     *
     * @param player the player who hit the block
     */
    public void hit(Player player) {
        if (!isHit) {
            this.rotation = 45; // Rotate 45 degrees
            this.isHit = true;
            int floorY = player.y+48;
            int randomInt=(int)(Math.random()*3);
            if(randomInt==0){
                coin = new Fish((int)position.x + PLATFORM_WIDTH / 2, (int)position.y,floorY);
            }else{
                coin = new Coin((int)position.x + PLATFORM_WIDTH / 2, (int)position.y,floorY);
            }
        }
    }

    /**
     * Updates the spawned coin or fish each frame
     *
     * @param player the player, passed through for collision checking
     */
    public void update(Player player) {
        if (coin != null) {
            coin.update(player);
        }
    }

     /** Inner class
     * Represents a collectible coin spawned by a LuckyBlock.
     * Floats upward from the block then falls back down to the player's floor level.
     */
    private class Coin implements Collidable{
        int x, y;
        private final int floorY;
        double velY = -8.0;
        double gravity = 0.5;
        int size = 12;

        /**
         * Constructs a Coin at the given position with the given floor limit.
         *
         * @param x      starting x position
         * @param y      starting y position
         * @param floorY the y level at which the coin stops falling
         */
        private Coin(int x, int y, int floorY) {
            this.x = x;
            this.y = y;
            this.floorY = floorY;
        }

        /**
         * Updates the coin's position each frame, applying gravity and
         * stopping it when it reaches the floor level.
         *
         * @param player the player (unused here, handled externally)
         */
        void update(Player player) {
            //coin goes up and then falls down
            velY += gravity;
            y += (int)velY;
            
            //stops the coin from going down forever, disppears after a little distance
            if (y >= floorY) {
                y=floorY;
                velY=0;
            }
        }

        /** Checks whether this coin overlaps with the given polygon.
         *
         * @param other the polygon to check against
         * @return true if the coin's center is inside the polygon
         */
        @Override
        public boolean collides(Polygon other) {
            Point coinCenter = new Point(x,y);
            return other.contains(coinCenter);
        }
        
        /** Called when the coin is collected — removes it from play.
         *
         * @param other the polygon that collected this coin (unused)
         */
        @Override
        public void onCollision(Polygon other){
            System.out.println("COIN COLLIDES");
            coin=null;
        }

        /**
         * Paints the coin as a gold-filled circle with a black outline.
         *
         * @param brush the Graphics context to paint with
         */
        void paint(Graphics brush) {
            brush.setColor(new Color(255, 215, 0)); // Gold color
            brush.fillOval((int)x - size/2, (int)y - size/2, size, size);
            brush.setColor(Color.BLACK);
            brush.drawOval((int)x - size/2, (int)y - size/2, size, size);
        }
    }

     /** Fish Inner class
     * A special fish power-up coin that grants the player a super jump boost
     * when collected. Rendered as a fish image instead of a circle.
     */
    private class Fish extends Coin{
        private final int floorY;

        /**
         * Constructs a Fish power-up at the given position.
         *
         * @param x      starting x position
         * @param y      starting y position
         * @param floorY the y level at which the fish stops falling
         */
        private Fish(int x, int y, int floorY) {
            super(x,y,floorY);
            this.floorY = floorY;
        }

        /**
         * Paints the fish image. Paints nothing if image fails to load.
         * @param brush the Graphics context to paint with
         */
        @Override
        void paint(Graphics brush) {
            try{
            BufferedImage fish = ImageIO.read(getClass().getResourceAsStream("/tiles/fish2.png"));
            brush.drawImage(fish,x-20, y-20, 30, 30, null);
            } catch(Exception e) {
                System.err.println("Image not found");
        }
        
    }

}
    
    /**
     * Checks whether the spawned coin or fish collides with the given player polygon.
     *
     * @param playerPoly the player's bounding polygon
     * @return true if a coin exists and overlaps the player polygon
     */
    public boolean coinCollidesWith(Polygon playerPoly) {
        return coin != null && coin.collides(playerPoly);
    }

    /**
     * Called when the player collects the coin or fish. Applies the appropriate
     * effect: increments coin count for a regular coin, or activates the super
     * jump boost for a fish.
     */
    public void onCollision(){
        System.out.println("COIN COLLIDES");
        if(coin instanceof Fish){
            Player.superJump = true;
            Player.superJumpEndTime=System.currentTimeMillis() + Player.SUPER_JUMP_DURATION_MS;
        } else{
            Player.coinCount++;
        }

        coin=null;
    }

    /**
     * Paints the lucky block. If not yet hit, draws a "?" in the center.
     * Also paints the spawned coin or fish if one is active.
     *
     * @param brush the Graphics context to paint with
     */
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
